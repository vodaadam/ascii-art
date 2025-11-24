package modules.filters.tone_filters

import modules.conversion.image.ImageGrey
import modules.error_reporter.FilterError
import modules.filters.Filter

trait ToneFilter extends Filter[ImageGrey, ImageGrey] {
  override def applyFilter(img: ImageGrey): Either[FilterError,ImageGrey]
}
