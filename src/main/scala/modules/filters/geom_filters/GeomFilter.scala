package modules.filters.geom_filters

import modules.conversion.image.ImageChar
import modules.error_reporter.FilterError
import modules.filters.Filter

trait GeomFilter extends Filter[ImageChar, ImageChar] {
  //smazat value 
  def value : Double
  override def applyFilter(img: ImageChar): Either[FilterError,ImageChar]
}
