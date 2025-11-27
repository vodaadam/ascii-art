package modules.ui.detector.source_detector

import modules.loader.{FromFile, ImageSource}
import modules.ui.UiError
import modules.ui.detector.ArgsDetector

class FromFileDetector extends SourceDetector {
  override def detect(args: List[String]): Either[UiError, ImageSource] = {
    args match {
      case "image" :: path :: Nil =>
        Right(FromFile(path))
      case "image" :: Nil =>
        Left(UiError.EmptySource("--image requires an image name as argument"))
      case _ =>
        Left(UiError.NotThisDetector)
    }
  }

}