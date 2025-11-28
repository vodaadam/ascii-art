package modules.ui.detector.source_detector

import modules.loader.ImageSource
import modules.ui.UiError
import modules.loader.FromJpg

class FromJpgDetector extends SourceDetector {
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