package modules.loader.decoder

import modules.loader.ImageRgb
import modules.loader.cell.RgbPixel

import java.awt.image.BufferedImage

final case class DecoderJpg() extends Decoder {
  override val name: String = "jpg"
  override def decode(src: BufferedImage): ImageRgb = {
    val w = src.getWidth
    val h = src.getHeight
    val buf = Vector.newBuilder[RgbPixel]
    buf.sizeHint(w * h)
    var y = 0
    while (y < h) {
      var x = 0
      while (x < w) {
        val rgb = src.getRGB(x, y)
        val r = (rgb >>> 16) & 0xFF
        val g = (rgb >>> 8) & 0xFF
        val b = rgb & 0xFF
        buf += RgbPixel(r, g, b)
        x += 1
      }
      y += 1
    }
    new ImageRgb(w, h, buf.result())
  }
}
