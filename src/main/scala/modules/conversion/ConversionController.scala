package modules.conversion

import modules.conversion.image.{ImageChar, ImageGrey, ImageRgb}
import modules.error_reporter.ConversionError
import modules.error_reporter.ConversionError._
import modules.conversion.image.cell.RgbPixel

import java.awt.image.BufferedImage

class ConversionController {

  def convertToRgb(img: BufferedImage): Either[ConversionError, ImageRgb] = {
    if (img == null)
      return Left(NullInputImage)

    val width  = img.getWidth
    val height = img.getHeight

    if (width <= 0 || height <= 0)
      return Left(EmptyInputImage)

    val pixelsBuilder = Vector.newBuilder[RgbPixel]
    pixelsBuilder.sizeHint(width * height)

    var y = 0
    while (y < height) {
      var x = 0
      while (x < width) {
        val rgb = img.getRGB(x, y)
        val r   = (rgb >> 16) & 0xff
        val g   = (rgb >> 8)  & 0xff
        val b   =  rgb        & 0xff
        pixelsBuilder += RgbPixel(r, g, b)
        x += 1
      }
      y += 1
    }

    val pixels = pixelsBuilder.result()
    Right(new ImageRgb(width, height, pixels))
  }

  def convertToGrey(img: ImageRgb): Either[ConversionError, ImageGrey] = {
    if (img == null)
      Left(NullInputImage)
    else if (img.width <= 0 || img.height <= 0)
      Left(EmptyInputImage)
    else
      Right(img.toGrey)
  }

  def convertToAscii(img: ImageGrey): Either[ConversionError, ImageChar] = ???
}
