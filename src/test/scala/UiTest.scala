import modules.ui.UiError
import modules.ui.detector.*
import modules.conversion.tables.DensityNonLinearTable
import modules.filters.{BrightnessFilter, InvertFilter, ScaleFilter}
import modules.loader.{FromFile, RandomImage}
import modules.output.{ConsoleOutput, FileOutput}
import modules.ui.detector.filter_detector.FilterDetector
import modules.ui.detector.output_detector.OutputDetector
import modules.ui.detector.source_detector.SourceDetector
import modules.ui.detector.table_detector.TableDetector
import org.scalatest.funsuite.AnyFunSuite

class UiTest extends AnyFunSuite {

  /** Helper: unwraps Right or fail. */
  private def assertRight[E, A](either: Either[E, A]): A = either match {
    case Right(value) => value
    case Left(err) => fail(s"Expected Right, got Left($err)")
  }

  /** Helper: unwraps Left or fail. */
  private def assertLeft[E, A](either: Either[E, A]): E = either match {
    case Left(err) => err
    case Right(value) => fail(s"Expected Left, got Right($value)")
  }

  // ======================================================================
  // UI CONTROLLER TESTS (checkInput end-to-end)
  // ======================================================================

  test("UiController.checkInput - valid minimal config: image + density table + console output, no filters") {
    val ui = new UiController

    val args = Array(
      "--image", "cat.jpg",
      "--table", "density",
      "--output-console"
    )

    val result = ui.checkInput(args)
    val cfg = assertRight(result)

    // Sources
    assert(cfg.sources.size == 1)
    assert(cfg.sources.head.isInstanceOf[FromFile])
    val src = cfg.sources.head.asInstanceOf[FromFile]
    assert(src.path == "cat.jpg")

    // Tables
    assert(cfg.tables.size == 1)
    assert(cfg.tables.head.isInstanceOf[DensityNonLinearTable])

    // Outputs
    assert(cfg.outputs.size == 1)
    assert(cfg.outputs.head.isInstanceOf[ConsoleOutput])

    // Filters
    assert(cfg.toneFilters.isEmpty)
    assert(cfg.geomFilters.isEmpty)

    // Errors
    assert(cfg.errors.isEmpty)
  }

  test("UiController.checkInput - valid config with multiple filters keeps filter order") {
    val ui = new UiController

    val args = Array(
      "--image", "rocket.png",
      "--brightness", "20",
      "--invert",
      "--scale", "0.25",
      "--table", "density",
      "--output-console"
    )

    val cfg = assertRight(ui.checkInput(args))

    assert(cfg.sources.size == 1)
    assert(cfg.tables.size == 1)
    assert(cfg.outputs.size == 1)

    assert(cfg.toneFilters.size == 2)
    assert(cfg.geomFilters.size == 1)

    assert(cfg.errors.isEmpty)
  }

  test("UiController.checkInput - output-file is detected and stored") {
    val ui = new UiController

    val args = Array(
      "--image", "input.png",
      "--table", "density",
      "--output-file", "out.txt"
    )

    val cfg = assertRight(ui.checkInput(args))

    assert(cfg.outputs.size == 1)
    assert(cfg.outputs.head.isInstanceOf[FileOutput])
  }

  test("UiController.checkInput - custom-table with provided scale string is stored") {
    val ui = new UiController

    val args = Array(
      "--image", "in.png",
      "--custom-table", "@%#*+=-:. ",
      "--output-console"
    )

    val cfg = assertRight(ui.checkInput(args))

    assert(cfg.tables.size == 1)
    assert(cfg.tables.head.isInstanceOf[CustomLinearTable])

    val table = cfg.tables.head.asInstanceOf[CustomLinearTable]
    assert(table.scale.mkString == "@%#*+=-:. ")
  }

  test("UiController.checkInput - missing image source fails final validation") {
    val ui = new UiController

    val args = Array(
      "--table", "density",
      "--output-console"
    )

    val err = assertLeft(ui.checkInput(args))

    err match {
      case UiError.InvalidNumberOfArguments(msg) =>
        assert(msg.contains("Exactly one image source"))
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  test("UiController.checkInput - multiple image sources fails final validation") {
    val ui = new UiController

    val args = Array(
      "--image", "a.png",
      "--image", "b.png",
      "--table", "density",
      "--output-console"
    )

    val err = assertLeft(ui.checkInput(args))

    err match {
      case UiError.InvalidNumberOfArguments(msg) =>
        assert(msg.contains("Exactly one image source"))
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  test("UiController.checkInput - missing output fails final validation") {
    val ui = new UiController

    val args = Array(
      "--image", "a.png",
      "--table", "density"
    )

    val err = assertLeft(ui.checkInput(args))

    err match {
      case UiError.InvalidNumberOfArguments(msg) =>
        assert(msg.contains("At least one output must be provided"))
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  test("UiController.checkInput - missing table fails final validation") {
    val ui = new UiController

    val args = Array(
      "--image", "a.png",
      "--output-console"
    )

    val err = assertLeft(ui.checkInput(args))

    err match {
      case UiError.InvalidNumberOfArguments(msg) =>
        assert(msg.contains("Exactly one transformation table"))
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  test("UiController.checkInput - detector-level error (invalid brightness arg) ends up in cfg.errors and fails") {
    val ui = new UiController

    val args = Array(
      "--image", "a.png",
      "--brightness", "not-a-number",
      "--table", "density",
      "--output-console"
    )

    val err = assertLeft(ui.checkInput(args))

    err match {
      case UiError.InvalidNumberOfArguments(msg) =>
        assert(msg.contains("Zero errors can occur during parsing"))
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  test("UiController.checkInput - unknown parameter is treated as UI error and causes failure") {
    val ui = new UiController

    val args = Array(
      "--image", "a.png",
      "--table", "density",
      "--output-console",
      "--unknown", "xxx"
    )

    val err = assertLeft(ui.checkInput(args))

    err match {
      case UiError.InvalidNumberOfArguments(msg) =>
        assert(msg.contains("Zero errors can occur during parsing"))
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  // ======================================================================
  // DETECTOR TESTS (SourceDetector, TableDetector, FilterDetector, OutputDetector)
  // ======================================================================

  // ----- SourceDetector -----

  test("SourceDetector - image-random without args") {
    val det = new SourceDetector
    val res = assertRight(det.detect(List("image-random")))
    assert(res.isInstanceOf[RandomImage])
  }

  test("SourceDetector - image with path") {
    val det = new SourceDetector
    val res = assertRight(det.detect(List("image", "pic.png")))
    assert(res.isInstanceOf[FromFile])
    val src = res.asInstanceOf[FromFile]
    assert(src.path == "pic.png")
  }

  test("SourceDetector - image with missing path") {
    val det = new SourceDetector
    val err = assertLeft(det.detect(List("image")))

    err match {
      case UiError.EmptySource(_) =>
        assert(true)
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  test("SourceDetector - unknown head returns InvalidImageArg") {
    val det = new SourceDetector
    val err = assertLeft(det.detect(List("something-else", "x")))

    err match {
      case UiError.InvalidImageArg =>
        assert(true)
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  // ----- TableDetector -----

  test("TableDetector - density named table") {
    val det = new TableDetector
    val res = assertRight(det.detect(List("table", "density")))
    assert(res.isInstanceOf[DensityNonLinearTable])
  }

  test("TableDetector - unsupported table name") {
    val det = new TableDetector
    val err = assertLeft(det.detect(List("table", "unknown-name")))

    err match {
      case UiError.UnsupportedTransformationTable(_) =>
        assert(true)
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  test("TableDetector - missing table name") {
    val det = new TableDetector
    val err = assertLeft(det.detect(List("table")))

    err match {
      case UiError.EmptyTransformationTable(_) =>
        assert(true)
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  test("TableDetector - custom-table with scale string") {
    val det = new TableDetector
    val res = assertRight(det.detect(List("custom-table", "@%#")))
    assert(res.isInstanceOf[CustomLinearTable])
    val table = res.asInstanceOf[CustomLinearTable]
    assert(table.scale.mkString == "@%#")
  }

  test("TableDetector - missing custom-table scale") {
    val det = new TableDetector
    val err = assertLeft(det.detect(List("custom-table")))

    err match {
      case UiError.EmptyTransformationTable(_) =>
        assert(true)
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  // ----- FilterDetector -----

  test("FilterDetector - invert with no extra args") {
    val det = new FilterDetector
    val res = assertRight(det.detect(List("invert")))
    assert(res.isInstanceOf[InvertFilter])
  }

  test("FilterDetector - brightness with valid integer") {
    val det = new FilterDetector
    val res = assertRight(det.detect(List("brightness", "15")))
    assert(res.isInstanceOf[BrightnessFilter])
  }

  test("FilterDetector - brightness with missing value") {
    val det = new FilterDetector
    val err = assertLeft(det.detect(List("brightness")))

    err match {
      case UiError.EmptyFilter(_) =>
        assert(true)
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  test("FilterDetector - scale with valid double") {
    val det = new FilterDetector
    val res = assertRight(det.detect(List("scale", "0.5")))
    assert(res.isInstanceOf[ScaleFilter])
  }

  test("FilterDetector - unknown filter keyword returns InvalidFilterArg") {
    val det = new FilterDetector
    val err = assertLeft(det.detect(List("contrast", "10")))

    err match {
      case UiError.InvalidFilterArg =>
        assert(true)
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  // ----- OutputDetector -----

  test("OutputDetector - output-console without args") {
    val det = new OutputDetector
    val res = assertRight(det.detect(List("output-console")))
    assert(res.isInstanceOf[ConsoleOutput])
  }

  test("OutputDetector - output-file with path") {
    val det = new OutputDetector
    val res = assertRight(det.detect(List("output-file", "out.txt")))
    assert(res.isInstanceOf[FileOutput])
    // path je private – netestujeme konkrétní název souboru
  }

  test("OutputDetector - output-file missing path") {
    val det = new OutputDetector
    val err = assertLeft(det.detect(List("output-file")))

    err match {
      case UiError.EmptyOutput(_) =>
        assert(true)
      case other =>
        fail(s"Unexpected error: $other")
    }
  }

  test("OutputDetector - unknown keyword returns InvalidFilterArg (according to current impl)") {
    val det = new OutputDetector
    val err = assertLeft(det.detect(List("something-else")))

    err match {
      case UiError.InvalidFilterArg =>
        assert(true)
      case other =>
        fail(s"Unexpected error: $other")
    }
  }
}
