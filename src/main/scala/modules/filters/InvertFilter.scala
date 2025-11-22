package modules.filters

import modules.conversion.image.ImageGrey
import modules.conversion.image.cell.GreyPixel

final class InvertFilter extends ToneFilter {

  private val White = 255
  
  override def apply(img: ImageGrey): ImageGrey = {
    val mapped = img.mapPixels { p =>
      GreyPixel(White - p.value)
    }

    mapped.asInstanceOf[ImageGrey]
  }

}
