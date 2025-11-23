package modules.filters.tone_filters

import modules.conversion.image.ImageGrey
import modules.conversion.image.cell.GreyPixel
import modules.error_reporter.FilterError

final class BrightnessFilter(delta: Int) extends ToneFilter {

  override def applyFilter(img: ImageGrey): Either[FilterError,ImageGrey] = {
    val mapped = img.mapPixels { p =>
      val raw = p.value + delta
      val clamped =
        if (raw < 0) 0
        else if (raw > 255) 255
        else raw

      GreyPixel(clamped)
    }

    
    Right(mapped.asInstanceOf[ImageGrey])
  }
}
