package modules.filters.tone_filters

import modules.conversion.image.ImageGrey
import modules.conversion.image.cell.GreyPixel
import modules.error_reporter.FilterError

final class InvertFilter extends ToneFilter {

  private val White = 255
  
  override def applyFilter(img: ImageGrey): Either[FilterError,ImageGrey] = {
    val mapped = img.mapPixels { p =>
      GreyPixel(White - p.value)
    }
    //asInstanceOf -- smazat
    Right(mapped[ImageGrey])
  }

}
