package modules.ui_handler

import modules.ui_handler.detector.*
import modules.error_reporter.UiError
import modules.conversion.tables.TransformationTable
import modules.conversion.image.{Image, ImageChar, ImageGrey}
import modules.filters.Filter
import modules.filters.geom_filters.GeomFilter
import modules.filters.tone_filters.ToneFilter
import modules.loader.source.ImageSource
import modules.output.Output
import modules.ui_handler.detector.filter_detector.FilterDetector

/** UI controller that validates user input. */
final class UiController {

  /** All available detectors. Order matters – first successful match wins. */
  val detectors: List[ArgsDetector[_]] =
    List(
      new TableDetector,
      new SourceDetector,
      new FilterDetector,
      new OutputDetector
    )

  /**
   * Checks CLI input, converts it to CliConfig and validates counts.
   *
   * @param args raw command-line arguments (e.g. from `def main(args: Array[String])`)
   */
  def checkInput(args: Array[String]): Either[UiError, CliConfig] = {
    val tokens: Array[RawToken] = ArgsTokenizer.tokenize(args)

    val cfgAfterParsing: CliConfig =
      tokens.foldLeft(CliConfig()) { (cfgAcc, token) =>
        detectOne(token.toList) match {
          case Right(value) =>
            updateConfig(cfgAcc, value)
          case Left(err) =>
            updateConfig(cfgAcc, err)
        }
      }

    validateConfig(cfgAfterParsing)
  }

  /** Tries all detectors on a single token. First success wins, otherwise returns last error. */
  private def detectOne(args: List[String]): Either[UiError, Any] = {
    var lastError: Option[UiError] = None

    for (det <- detectors) {
      val d = det.asInstanceOf[ArgsDetector[Any]]
      d.detect(args) match {
        case Right(value) =>
          return Right(value)
        case Left(err) =>
          lastError = Some(err)
      }
    }

    Left(lastError.getOrElse(UiError.InvalidUiArgs("Unknown argument")))
  }

  /** Adds detected value into the correct list inside CliConfig. */
  private def updateConfig(cfg: CliConfig, value: Any): CliConfig = value match {
    case src: ImageSource =>
      cfg.copy(sources = cfg.sources :+ src)

    case out: Output =>
      cfg.copy(outputs = cfg.outputs :+ out)

    case table: TransformationTable =>
      cfg.copy(tables = cfg.tables :+ table)

    case tf: ToneFilter =>
      cfg.copy(toneFilters = cfg.toneFilters :+ tf)

    case gf: GeomFilter =>
      cfg.copy(geomFilters = cfg.geomFilters :+ gf)

    case err: UiError =>
      cfg.copy(errors = cfg.errors :+ err)

    case _ =>
      val err = UiError.InvalidUiArgs(s"Unexpected value: $value")
      cfg.copy(errors = cfg.errors :+ err)
  }

  /** Final validation of required counts. */
  private def validateConfig(cfg: CliConfig): Either[UiError, CliConfig] = {
    if (cfg.sources.size != 1)
      return Left(UiError.InvalidNumberOfArguments("Exactly one image source must be provided"))
    if (cfg.outputs.isEmpty)
      return Left(UiError.InvalidNumberOfArguments("At least one output must be provided"))
    if (cfg.tables.size != 1)
      return Left(UiError.InvalidNumberOfArguments("Exactly one transformation table must be provided"))
    if (cfg.errors.nonEmpty)
      return Left(UiError.InvalidNumberOfArguments("Zero errors can occur during parsing"))
    Right(cfg)
  }
}
