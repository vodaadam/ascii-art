package modules.conversion.image

import modules.conversion.image.ImageGrey
import modules.loader.cell.{GreyPixel, RgbPixel}

final class ImageRgb(
                      val width: Int,
                      val height: Int,
                      private val data: Vector[RgbPixel]
                    ) extends ImagePixel {
  type Elem = RgbPixel

  require(width >= 0 && height >= 0, "Invalid dimensions")
  require(data.length == width * height, "Data size mismatch for RGB image")

  private def idx(x: Int, y: Int): Int = y * width + x

  private def check(x: Int, y: Int): Unit =
    if (x < 0 || y < 0 || x >= width || y >= height)
      throw new IllegalArgumentException(s"Index out of bounds: ($x,$y) for $width x $height")

  override def get(x: Int, y: Int): RgbPixel = {
    check(x, y); data(idx(x, y))
  }

  def r(x: Int, y: Int): Int = get(x, y).r

  def g(x: Int, y: Int): Int = get(x, y).g

  def b(x: Int, y: Int): Int = get(x, y).b

  override def coords: Iterator[(Int, Int)] =
    Iterator.range(0, height).flatMap(y => Iterator.range(0, width).map(x => (x, y)))

  override def mapPixels(f: RgbPixel => RgbPixel): ImagePixel.Aux[RgbPixel] = {
    val mapped = data.map(f)
    new ImageRgb(width, height, mapped)
  }

  def toGrey: ImageGrey = {
    def clamp(v: Int): Int = if (v < 0) 0 else if (v > 255) 255 else v

    val out = Vector.newBuilder[GreyPixel]
    out.sizeHint(width * height)
    var y = 0
    while (y < height) {
      var x = 0
      while (x < width) {
        val p = get(x, y)
        val g = math.round(0.3 * p.r + 0.59 * p.g + 0.11 * p.b).toInt
        out += GreyPixel(clamp(g))
        x += 1
      }
      y += 1
    }
    new ImageGrey(width, height, out.result())
  }
}
