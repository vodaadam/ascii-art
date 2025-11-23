package modules.ui_handler.detector

import modules.error_reporter.UiError

final class OutputDetector extends ArgsDetector[String] {
  override def detect(args: List[String]): Either[UiError, String] = Right("hello")

}
