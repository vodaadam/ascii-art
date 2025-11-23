package modules.filters

import modules.conversion.image.ImageGrey
import modules.error_reporter.FilterError

trait ToneFilter extends Filter[ImageGrey, ImageGrey] {
  override def applyFilter(img: ImageGrey): Either[FilterError,ImageGrey]
}
