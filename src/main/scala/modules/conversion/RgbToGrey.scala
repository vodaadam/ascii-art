package modules.conversion

import modules.image.{ImageRgb, ImageGrey}
import modules.image.cell.GreyPixel

object RgbToGrey {

  def convert(img: ImageRgb): Either[ConversionError, ImageGrey] = {
    def clamp(v: Int): Int =
      if (v < 0) 0
      else if (v > 255) 255
      else v

    val width  = img.width
    val height = img.height

    val greyPixels: Vector[GreyPixel] =
      img.coords
        .map { case (x, y) =>
          val p = img.get(x, y)
          val g = math.round(0.3 * p.r + 0.59 * p.g + 0.11 * p.b).toInt
          GreyPixel(clamp(g))
        }
        .toVector

    try {
      Right(new ImageGrey(width, height, greyPixels))
    } catch {
      case e: IllegalArgumentException =>
        Left(ConversionError.InvalidImage(e.getMessage))
    }
  }
}
