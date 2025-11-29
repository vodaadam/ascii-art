package modules.ui.detector.source_detector

import modules.loader.{FromPng, ImageSource}
import modules.ui.UiError

/** Detects PNG image source. */
final class FromPngDetector extends SourceDetector {

  /**
   * Parses PNG source.
   *
   * @param args argument chunk
   * @return FromPng or UI error
   */
  override def detect(args: List[String]): Either[UiError, ImageSource] = {
    args match {
      case "image" :: path :: Nil if path.toLowerCase.endsWith(".png") =>
        Right(FromPng(path))
      case "image" :: _ :: Nil =>
        Left(UiError.NotThisDetector)
      case "image" :: Nil =>
        Left(UiError.EmptySource("--image requires an image name as argument"))
      case _ =>
        Left(UiError.NotThisDetector)
    }
  }
}
