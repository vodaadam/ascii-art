package modules.conversion.converters

import modules.image.{GreyPixel, ImageGrey, ImageRgb, Pixel}

/** Converts RGB image to grey image. */
final class RgbToGreyConverter extends Converter[ImageRgb, ImageGrey] {

  /**
   * Clamps value to 0..255.
   *
   * @param v input value
   * @return clamped value
   */
  private def clamp(v: Int): Int =
    if (v < 0) 0
    else if (v > 255) 255
    else v

  /**
   * Converts RGB image to greyscale.
   *
   * @param img RGB image
   * @return grey image
   */
  override def convert(img: ImageRgb): ImageGrey = {
    val width  = img.width
    val height = img.height

    val greyPixels =
      img.coords
        .map { case (x, y) =>
          val p = img.get(x, y)
          val g = math.round(0.3 * p.r + 0.59 * p.g + 0.11 * p.b).toInt
          GreyPixel(clamp(g))
        }
        .toVector

    new ImageGrey(width, height, greyPixels)
  }
}
