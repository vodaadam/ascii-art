package modules.filters

import modules.conversion.image.Image
import modules.error_reporter.FilterError

trait Filter[-In <: Image, +Out <: Image] {
  
  def applyFilter(img: In): Either[FilterError,Out]
  //protected
  def apply(img: In): Either[FilterError,Out] = {
    //smazat
    if(img == null)
      return Left(FilterError.NullInputImage)
    //smazat
    if(img.width <= 0 || img.height <= 0)
      return Left(FilterError.InvalidDimensions(
        s"Image dimensions are invalid: ${img.width}x${img.height}"
      ))

    applyFilter(img)
  }
}

