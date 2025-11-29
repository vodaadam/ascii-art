package modules.ui.detector.filter_detector

import modules.filters.BrightnessFilter
import modules.ui.UiError
import scala.util.Try

/** Detects --brightness filter argument. */
final class BrightnessDetector extends FilterDetector {

  /**
   * Parses brightness filter from args.
   *
   * @param args argument chunk
   * @return BrightnessFilter or UI error
   */
  override def detect(args: List[String]): Either[UiError, BrightnessFilter] = args match {
    case "brightness" :: value :: Nil =>
      Try(value.toInt).toOption match {
        case Some(v) =>
          Right(new BrightnessFilter(v))
        case None =>
          Left(UiError.InvalidFilterArg("--brightness requires an integer argument"))
      }

    case "brightness" :: _ =>
      Left(UiError.InvalidFilterArg("--brightness must have exactly one integer argument"))

    case _ =>
      Left(UiError.NotThisDetector)
  }
}
