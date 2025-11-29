package modules.ui.detector.source_detector

import modules.loader.ImageSource
import modules.ui.UiError
import modules.loader.FromJpg

/** Detects JPG image source. */
final class FromJpgDetector extends SourceDetector {

  /**
   * Parses JPG source.
   *
   * @param args argument chunk
   * @return FromJpg or UI error
   */
  override def detect(args: List[String]): Either[UiError, ImageSource] = {
    args match {
      case "image" :: path :: Nil if path.toLowerCase.endsWith(".jpg") =>
        Right(FromJpg(path))
      case "image" :: _ :: Nil =>
        Left(UiError.NotThisDetector)
      case "image" :: Nil =>
        Left(UiError.EmptySource("--image requires an image name as argument"))
      case _ =>
        Left(UiError.NotThisDetector)
    }
  }
}
