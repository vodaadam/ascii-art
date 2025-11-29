package modules.ui.detector.filter_detector

import modules.filters.{Filter, InvertFilter}
import modules.image.Image
import modules.ui.UiError
import modules.ui.detector.ArgsDetector

/** Detects --invert filter argument. */
final class InvertDetector extends FilterDetector {

  /**
   * Parses invert filter.
   *
   * @param args argument chunk
   * @return InvertFilter or UI error
   */
  override def detect(args: List[String]): Either[UiError, InvertFilter] = {
    args match {
      case "invert" :: Nil =>
        Right(new InvertFilter)
      case "invert" :: _ =>
        Left(UiError.InvalidFilterArg("--invert cannot have any parameter"))
      case _ =>
        Left(UiError.NotThisDetector)
    }
  }
}
