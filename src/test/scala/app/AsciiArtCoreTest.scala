package app

import modules.app.AsciiArtCore
import modules.conversion.{LinearTable, TransformationTable}
import modules.filters.{BrightnessFilter, Filter}
import modules.filters.dispatchers.{BrightnessDispatcher, InvertDispatcher, ScaleDispatcher}
import modules.image.{GreyPixel, ImageChar, ImageGrey, ImageRgb, RgbPixel}
import modules.loader.ImageSource
import modules.output.{Output, OutputError}
import modules.ui.FilterController
import modules.ui.model.ProgramPlan
import org.scalatest.funsuite.AnyFunSuite

class AsciiArtCoreTest extends AnyFunSuite {

  test("run simple pipeline with random source is not crashing") {
    val filterController = new FilterController(
      Vector(new BrightnessDispatcher, new InvertDispatcher, new ScaleDispatcher)
    )

    val src = new modules.loader.RandomImage(2, 2, 123L)
    val table: TransformationTable = new LinearTable(Vector('a', 'b'))
    val out = new Output {
      override def output(string: String) = Right(())
    }

    val plan = ProgramPlan(
      source = src,
      table = table,
      filters = Vector.empty[Filter[?]],
      outputs = Vector(out)
    )

    val core = AsciiArtCore(filterController)
    val res = core.run(plan)
    assert(res.isRight)
  }

  test("run pipeline with brightness filter succeeds") {
    val filterController = new FilterController(
      Vector(new BrightnessDispatcher, new InvertDispatcher, new ScaleDispatcher)
    )

    val src = new modules.loader.RandomImage(3, 3, 999L)
    val table: TransformationTable = new LinearTable(Vector('a', 'b', 'c'))
    val filter = new BrightnessFilter(10)
    val out = new Output {
      override def output(string: String) = Right(())
    }

    val plan = ProgramPlan(
      source = src,
      table = table,
      filters = Vector(filter),
      outputs = Vector(out)
    )

    val core = AsciiArtCore(filterController)
    val res = core.run(plan)
    assert(res.isRight)
  }

  test("run fails when output fails and returns error message") {
    val filterController = new FilterController(
      Vector(new BrightnessDispatcher, new InvertDispatcher, new ScaleDispatcher)
    )

    val imgRgb = new ImageRgb(1, 1, Vector(RgbPixel(10, 20, 30)))

    val src = new ImageSource {
      override def load() = Right(imgRgb)
    }

    val table: TransformationTable = new LinearTable(Vector('a', 'b'))
    val failingOutput = new Output {
      override def output(string: String) =
        Left(OutputError.WriteFailed("boom"))
    }

    val plan = ProgramPlan(
      source = src,
      table = table,
      filters = Vector.empty[Filter[?]],
      outputs = Vector(failingOutput)
    )

    val core = AsciiArtCore(filterController)
    val res = core.run(plan)
    assert(res.isLeft)
    assert(res.left.toOption.get.contains("boom"))
  }
}
