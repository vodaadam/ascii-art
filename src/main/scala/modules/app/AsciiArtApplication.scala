package modules.app

import modules.filters.dispatchers.{BrightnessDispatcher, InvertDispatcher, ScaleDispatcher}
import modules.ui.detector.filter_detector.*
import modules.ui.detector.output_detector.*
import modules.ui.detector.source_detector.*
import modules.ui.detector.table_detector.*
import modules.ui.model.ProgramPlan
import modules.ui.{FilterController, ProgramArgsController, UiError}

/** Entry point of ASCII art application. */
object AsciiArtApplication {

  /**
   * Runs application from CLI.
   *
   * @param args command line arguments
   */
  def main(args: Array[String]): Unit = {
    val sourcesExecutor = new SourcesDetectorExecutor(
      List(
        new FromJpgDetector,
        new FromPngDetector,
        new RandomImageDetector
      )
    )

    val tablesExecutor = new TablesDetectorExecutor(
      List(
        new PaulBourkeDetector,
        new DensityBucketsDetector,
        new CustomTableDetector
      )
    )

    val filtersExecutor = new FiltersDetectorExecutor(
      List(
        new BrightnessDetector,
        new InvertDetector,
        new ScaleDetector
      )
    )

    val outputsExecutor = new OutputsDetectorExecutor(
      List(
        new ConsoleOutputDetector,
        new FileOutputDetector
      )
    )

    val argsController = new ProgramArgsController(
      sourcesExecutor,
      tablesExecutor,
      filtersExecutor,
      outputsExecutor
    )

    val filterController = new FilterController(
      Vector(
        new BrightnessDispatcher,
        new InvertDispatcher,
        new ScaleDispatcher
      )
    )

    // parsing arguments to program plan
    argsController.parse(args.toList) match {
      case Left(err) =>
        printUiError(err)
        sys.exit(1)

      case Right(plan) =>
        // starting core pipeline
        val asciiArtCore = AsciiArtCore(filterController)

        asciiArtCore.run(plan) match {
          case Left(errMsg) =>
            Console.err.println(s"Error: $errMsg")
            sys.exit(1)
          case Right(_) =>
            ()
        }
    }
  }

  /**
   * Prints user-friendly UI error.
   *
   * @param err UI error value
   */
  private def printUiError(err: UiError): Unit = {
    val msg = err match {
      case UiError.MultipleImageSources => "Multiple image sources provided only one allowed"
      case UiError.MissingImageSource => "Missing image source"
      case UiError.UnexpectedValue(v) =>
        s"Unexpected argument value: '$v'"
      case UiError.InvalidFilterArg(m) => m
      case UiError.InvalidOutputArg(m) => m
      case UiError.InvalidSourceArg(m) => m
      case UiError.InvalidTableArg(m) => m
      case UiError.EmptySource(m) => m
      case UiError.MissingTableArg => "Missing --table argument"
      case UiError.MultipleImageArgs => "Multiple image arguments provided"
      case UiError.EmptyOutput(m) => m
      case UiError.EmptyFilter(m) => m
      case UiError.InvalidUiArgs(m) => m
      case UiError.UnknownArgument(m) => s"Unknown argument (or combination): $m"
      case UiError.NotThisDetector => "Internal error: NotThisDetector surfaced too high"
      case other => other.toString
    }

    Console.err.println(s"UI error: $msg")
  }
}
