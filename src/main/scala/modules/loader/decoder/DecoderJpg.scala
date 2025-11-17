package modules.loader.decoder

import modules.error_reporter.LoadError
import modules.loader.ImageRgb
import modules.loader.cell.RgbPixel

import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO

final case class DecoderJpg() extends Decoder {
  override val name: String = "jpg"
  override def decode(file : File): Either[LoadError,ImageRgb] = {
    if (!canDecode(file)) {
      return Left(LoadError.UnsupportedExtension(file.getName))
    }
    
    val imageBuffered = ImageIO.read(file)
    val width = imageBuffered.getWidth
    val height = imageBuffered.getHeight
    
    val buf = Vector.newBuilder[RgbPixel]
    buf.sizeHint(width * height)
    var y = 0
    while (y < height) {
      var x = 0
      while (x < width) {
        val rgb = imageBuffered.getRGB(x, y)
        val r = (rgb >>> 16) & 0xFF
        val g = (rgb >>> 8) & 0xFF
        val b = rgb & 0xFF
        buf += RgbPixel(r, g, b)
        x += 1
      }
      y += 1
    }
    Right(new ImageRgb(width, height, buf.result()))
  }
}
