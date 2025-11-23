package modules.ui_handler.detector

import modules.RawToken
import modules.conversion.image.Image
import modules.error_reporter.UiError

trait ArgsDetector[Out] {
  def detect(args: List[String]): Either[UiError, Out]

}
