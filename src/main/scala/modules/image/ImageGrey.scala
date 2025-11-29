package modules.image

/** Greyscale image backed by GreyPixel values. */
final class ImageGrey(
                       val width: Int,
                       val height: Int,
                       private val data: Vector[GreyPixel]
                     ) extends ImagePixel[GreyPixel] {

  require(width >= 0 && height >= 0, "Invalid dimensions")
  require(data.length == width * height, "Data size mismatch for grey image")

  /**
   * Computes linear index for coordinates.
   *
   * @param x x coordinate
   * @param y y coordinate
   * @return index in data vector
   */
  private def idx(x: Int, y: Int): Int = y * width + x

  /**
   * Checks coordinate bounds.
   *
   * @param x x coordinate
   * @param y y coordinate
   */
  private def check(x: Int, y: Int): Unit =
    if (x < 0 || y < 0 || x >= width || y >= height)
      throw new IllegalArgumentException(s"Index out of bounds: ($x,$y) for $width x $height")

  /**
   * Returns grey pixel at coordinates.
   *
   * @param x x coordinate
   * @param y y coordinate
   * @return grey pixel
   */
  override def get(x: Int, y: Int): GreyPixel = {
    check(x, y);
    data(idx(x, y))
  }

  /**
   * Returns grey value 0..255.
   *
   * @param x x coordinate
   * @param y y coordinate
   * @return grey value
   */
  def grey(x: Int, y: Int): Int = get(x, y).value

  /**
   * Iterates over all coordinates.
   *
   * @return iterator of (x, y) pairs
   */
  override def coords: Iterator[(Int, Int)] =
    Iterator.range(0, height).flatMap(y => Iterator.range(0, width).map(x => (x, y)))

  /**
   * Maps all pixels with given function.
   *
   * @param f mapping function
   * @return new greyscale image
   */
  override def mapPixels(f: GreyPixel => GreyPixel): ImageGrey = {
    val mapped = data.map(f)
    new ImageGrey(width, height, mapped)
  }
}
