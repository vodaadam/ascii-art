package modules.filters

import modules.conversion.image.ImageChar
import modules.error_reporter.FilterError

trait GeomFilter extends Filter[ImageChar, ImageChar] {
  def value : Double
  override def applyFilter(img: ImageChar): Either[FilterError,ImageChar]
}
