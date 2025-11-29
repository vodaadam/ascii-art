package modules.filters

import modules.image.{GreyPixel, ImageGrey}

/**
 * Adjusts brightness by delta.
 *
 * @param delta value added to pixels
 */
final class BrightnessFilter(delta: Int) extends Filter[ImageGrey] {

  /**
   * Applies brightness change.
   *
   * @param img grey input image
   * @return adjusted image or error
   */
  override def apply(img: ImageGrey): Either[FilterError,ImageGrey] = {
    val mapped = img.mapPixels { p =>
      val raw = p.value + delta
      val clamped =
        if (raw < 0) 0
        else if (raw > 255) 255
        else raw

      GreyPixel(clamped)
    }

    Right(mapped)
  }
}
