package modules.loader

import modules.loader.cell.RgbPixel

final class ImageRandom(width: Int, height: Int, seed: Long) extends ImageSource {
  require(width > 0 && height > 0, s"Invalid dimensions: ${width}x${height}")

  override def load(): ImageRgb = {
    val rnd = new scala.util.Random(seed)
    val pixels = Vector.fill(width * height) {
      RgbPixel(rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256))
    }
    new ImageRgb(width, height, pixels)
  }
}
