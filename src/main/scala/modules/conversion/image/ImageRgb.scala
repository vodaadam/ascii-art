package modules.conversion.image

import modules.conversion.image.cell.{GreyPixel, RgbPixel}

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
}
