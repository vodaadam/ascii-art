package modules.ui.detector.source_detector

import modules.loader.{ImageSource, RandomImage}
import modules.ui.UiError

/** Detects random image source. */
class RandomImageDetector extends SourceDetector {

  /**
   * Parses random image option.
   *
   * @param args argument chunk
   * @return RandomImage or NotThisDetector
   */
  override def detect(args: List[String]): Either[UiError, ImageSource] = {
    args match {
      case "image-random" :: Nil =>
        // hardcoded values, my implementation does support input where user can specify them
        Right(RandomImage(128,128,123455L))
      case _ =>
        Left(UiError.NotThisDetector)
    }
  }
}
