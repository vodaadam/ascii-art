package modules.filters

import modules.image.{GreyPixel, ImageGrey}

/** Inverts greyscale values. */
final class InvertFilter extends Filter[ImageGrey] {

  /** Maximum white value. */
  private val White = 255

  /**
   * Applies inversion to image.
   *
   * @param img grey input image
   * @return inverted image or error
   */
  override def apply(img: ImageGrey): Either[FilterError,ImageGrey] = {
    val mapped = img.mapPixels { p =>
      GreyPixel(White - p.value)
    }
    Right(mapped)
  }
}
