package modules.ui.detector.output_detector

import modules.output.{FileOutput, Output}
import modules.ui.UiError

/** Detects file output option. */
final class FileOutputDetector extends OutputDetector {

  /**
   * Parses file output.
   *
   * @param args argument chunk
   * @return FileOutput or UI error
   */
  override def detect(args: List[String]): Either[UiError, Output] =
    args match {
      case "output-file" :: path :: Nil =>
        Right(new FileOutput(path))

      case "output-file" :: _ =>
        Left(UiError.InvalidOutputArg("--output-file must have exactly one path argument"))

      case _ =>
        Left(UiError.NotThisDetector)
    }
}
