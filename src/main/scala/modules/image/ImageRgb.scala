package modules.image

/** RGB image backed by RgbPixel values. */
final class ImageRgb(
                      val width: Int,
                      val height: Int,
                      private val data: Vector[RgbPixel]
                    ) extends ImagePixel[RgbPixel] {

  require(width >= 0 && height >= 0, "Invalid dimensions")
  require(data.length == width * height, "Data size mismatch for RGB image")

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
   * Returns RGB pixel at coordinates.
   *
   * @param x x coordinate
   * @param y y coordinate
   * @return RGB pixel
   */
  override def get(x: Int, y: Int): RgbPixel = {
    check(x, y); data(idx(x, y))
  }

  /**
   * Returns red channel.
   *
   * @param x x coordinate
   * @param y y coordinate
   * @return red value
   */
  def r(x: Int, y: Int): Int = get(x, y).r

  /**
   * Returns green channel.
   *
   * @param x x coordinate
   * @param y y coordinate
   * @return green value
   */
  def g(x: Int, y: Int): Int = get(x, y).g

  /**
   * Returns blue channel.
   *
   * @param x x coordinate
   * @param y y coordinate
   * @return blue value
   */
  def b(x: Int, y: Int): Int = get(x, y).b

  /**
   * Iterates over all coordinates.
   *
   * @return iterator of (x, y) pairs
   */
  override def coords: Iterator[(Int, Int)] =
    Iterator.range(0, height).flatMap(y => Iterator.range(0, width).map(x => (x, y)))

  /**
   * Maps all RGB pixels.
   *
   * @param f mapping function
   * @return new RGB image
   */
  override def mapPixels(f: RgbPixel => RgbPixel): ImageRgb = {
    val mapped = data.map(f)
    new ImageRgb(width, height, mapped)
  }
}
