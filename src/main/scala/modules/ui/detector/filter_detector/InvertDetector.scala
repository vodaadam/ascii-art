package modules.ui_handler.detector.filter_detector

import modules.error_reporter.UiError
import modules.filters.Filter
import modules.image.Image
import modules.ui_handler.detector.ArgsDetector

class InvertDetector extends FilterDetector {
  override def detect(args: List[String]): Either[UiError, Filter[_ <: Image, _ <: Image]] = {
    ???
  }

}
