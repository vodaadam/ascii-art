package modules.conversion

import modules.conversion.image.{Image, ImageChar, ImageGrey, ImageRgb}
import modules.error_reporter.ConversionError
import modules.error_reporter.ConversionError.*
import modules.conversion.image.cell.{GreyPixel, RgbPixel}
import modules.conversion.tables.TransformationTable

import java.awt.image.BufferedImage

//presunout do ui 
class ConversionController(private val transformationTable: TransformationTable) {

  private def validateImage[I <: Image](img: I): Either[ConversionError, I] = {
    if (img == null)
      Left(NullInputImage)
    else if (img.width <= 0 || img.height <= 0)
      Left(EmptyInputImage)
    else
      Right(img)
  }

  
  //trait convertor Convertor[S,T]
  // convert to rgb uz nebudu mit loader bude vracet image rgb 
  def convertToRgb(img: BufferedImage): Either[ConversionError, ImageRgb] = {
    if (img == null)
      return Left(NullInputImage)

    val width = img.getWidth
    val height = img.getHeight

    if (width <= 0 || height <= 0)
      return Left(EmptyInputImage)

    val pixelsIter: Iterator[RgbPixel] =
      for {
        y <- Iterator.range(0, height)
        x <- Iterator.range(0, width)
      } yield {
        val rgb = img.getRGB(x, y)
        val r = (rgb >> 16) & 0xff
        val g = (rgb >> 8) & 0xff
        val b = rgb & 0xff
        RgbPixel(r, g, b)
      }

    val pixels = pixelsIter.toVector
    Right(new ImageRgb(width, height, pixels))
  }

  def convertToGrey(img: ImageRgb): Either[ConversionError, ImageGrey] = {
    def clamp(v: Int): Int =
      if (v < 0) 0
      else if (v > 255) 255
      else v

    validateImage(img).map { validImg =>
      val width = validImg.width
      val height = validImg.height

      val greyPixels: Vector[GreyPixel] =
        validImg.coords
          .map { case (x, y) =>
            val p = validImg.get(x, y)
            val g = math.round(0.3 * p.r + 0.59 * p.g + 0.11 * p.b).toInt
            GreyPixel(clamp(g))
          }
          .toVector

      new ImageGrey(width, height, greyPixels)
    }
  }

  def convertToAscii(img: ImageGrey): Either[ConversionError, ImageChar] = {
    validateImage(img) match {
      case Left(err) => Left(err)
      case Right(validGrey) => transformationTable.mapImage(validGrey)
    }
  }
  //convert to String jeste 
}
