package modules.loader

import modules.image.ImageRgb
import modules.image.cell.RgbPixel

import java.awt.image.BufferedImage
import java.io.File

abstract class FromFile(path: String) extends ImageSource {
  protected def decode(file : File) : Either[LoadError,BufferedImage] = ???
  protected final def toRgb(bufferedImage : BufferedImage) : Either[LoadError,ImageRgb] = {
    if (bufferedImage == null)
      return Left(LoadError.DecodeFailed("Decoder returned null BufferedImage"))

    val width = bufferedImage.getWidth
    val height = bufferedImage.getHeight

    val pixelsIter: Iterator[RgbPixel] =
      for {
        y <- Iterator.range(0, height)
        x <- Iterator.range(0, width)
      } yield {
        val rgb = bufferedImage.getRGB(x, y)
        val r = (rgb >> 16) & 0xff
        val g = (rgb >> 8) & 0xff
        val b = rgb & 0xff
        RgbPixel(r, g, b)
      }

    val pixels = pixelsIter.toVector

    try {
      Right(new ImageRgb(width, height, pixels))
    } catch {
      // catching require from ImageRgb
      case e: IllegalArgumentException =>
        Left(LoadError.DecodeFailed(e.getMessage))
    }
  }
  final override def load(): Either[LoadError, ImageRgb] = {
    val file = new File(path)

    if (!file.exists())
      return Left(LoadError.FileNotFound(path))
    
    if (!file.exists())
      return Left(LoadError.FileNotFound(path))

    for {
      buf <- decode(file)
      rgb <- toRgb(buf)
    } yield rgb
  }
}
