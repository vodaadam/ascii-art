package modules.loader.decoder

import modules.loader.ImageRgb
import modules.loader.cell.RgbPixel

import java.awt.image.BufferedImage

final case class DecoderPng(bg: (Int, Int, Int) = (255, 255, 255)) extends Decoder {
  override val name: String = "png"
  override def decode(src: BufferedImage): ImageRgb = {
    val (br, bgG, bb) = bg
    val w = src.getWidth
    val h = src.getHeight
    val buf = Vector.newBuilder[RgbPixel]
    buf.sizeHint(w * h)
    var y = 0
    while (y < h) {
      var x = 0
      while (x < w) {
        val argb = src.getRGB(x, y)
        val a = (argb >>> 24) & 0xFF
        val r = (argb >>> 16) & 0xFF
        val g = (argb >>> 8) & 0xFF
        val b = argb & 0xFF
        val R = (r * a + br * (255 - a)) / 255
        val G = (g * a + bgG * (255 - a)) / 255
        val B = (b * a + bb * (255 - a)) / 255
        buf += RgbPixel(R, G, B)
        x += 1
      }
      y += 1
    }
    new ImageRgb(w, h, buf.result())
  }
}
