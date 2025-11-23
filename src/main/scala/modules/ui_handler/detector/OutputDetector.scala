package modules.ui_handler.detector

import modules.conversion.image.Image
import modules.error_reporter.UiError
import modules.filters.Filter
import modules.ui_handler.detector.ArgsDetector

object OutputDetector extends ArgsDetector[String] {
  override def detect(args : List[String]): Either[UiError, String] = ???

}
