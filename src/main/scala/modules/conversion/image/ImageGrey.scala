package modules.conversion.image

import modules.conversion.image.cell.GreyPixel

final class ImageGrey(
                       val width: Int,
                       val height: Int,
                       private val data: Vector[GreyPixel]
                     ) extends ImagePixel {
  type Elem = GreyPixel

  require(width >= 0 && height >= 0, "Invalid dimensions")
  require(data.length == width * height, "Data size mismatch for grey image")

  private def idx(x: Int, y: Int): Int = y * width + x

  private def check(x: Int, y: Int): Unit =
    if (x < 0 || y < 0 || x >= width || y >= height)
      throw new IllegalArgumentException(s"Index out of bounds: ($x,$y) for $width x $height")

  override def get(x: Int, y: Int): GreyPixel = {
    check(x, y);
    data(idx(x, y))
  }

  /** 0..255 */
  def grey(x: Int, y: Int): Int = get(x, y).value

  override def coords: Iterator[(Int, Int)] =
    Iterator.range(0, height).flatMap(y => Iterator.range(0, width).map(x => (x, y)))

  override def mapPixels(f: GreyPixel => GreyPixel): ImagePixel.Aux[GreyPixel] = {
    val mapped = data.map(f)
    new ImageGrey(width, height, mapped) // immutable new instance
  }
}

