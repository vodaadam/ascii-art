package modules.filters

import modules.filters.FilterError
import modules.image.{GreyPixel, ImageGrey}

final class InvertFilter extends Filter[ImageGrey] {

  private val White = 255
  
  override def apply(img: ImageGrey): Either[FilterError,ImageGrey] = {
    val mapped = img.mapPixels { p =>
      GreyPixel(White - p.value)
    }
    Right(mapped)
  }

}
