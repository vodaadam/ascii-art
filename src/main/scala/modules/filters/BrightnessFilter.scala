package modules.filters

import modules.conversion.image.ImageGrey
import modules.conversion.image.cell.GreyPixel

final class BrightnessFilter(delta: Int) extends ToneFilter {

  override def apply(img: ImageGrey): ImageGrey = {
    val mapped = img.mapPixels { p =>
      val raw = p.value + delta
      val clamped =
        if (raw < 0) 0
        else if (raw > 255) 255
        else raw

      GreyPixel(clamped)
    }
    
    mapped.asInstanceOf[ImageGrey]
  }
}
