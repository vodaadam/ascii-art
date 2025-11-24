package modules.ui_handler.detector

import modules.error_reporter.UiError

trait ArgsDetector[Out] {
  def detect(args: List[String]): Either[UiError, Out]

}
