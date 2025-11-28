package modules.ui.detector.output_detector

import modules.output.{ConsoleOutput, Output}
import modules.ui.UiError

final class ConsoleOutputDetector extends OutputDetector {
  override def detect(args: List[String]): Either[UiError, Output] =
    args match {
      case "output-console" :: Nil =>
        Right(new ConsoleOutput)
      case _ =>
        Left(UiError.NotThisDetector)
    }
}
