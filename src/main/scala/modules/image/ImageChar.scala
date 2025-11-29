package modules.image

/** Character-based image used for ASCII art. */
final class ImageChar(
                       val width: Int,
                       val height: Int,
                       private val data: Vector[Char]
                     ) extends Image {

  require(width >= 0 && height >= 0, "Invalid dimensions")
  require(data.length == width * height, "Data size mismatch for char image")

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
   * Iterates over all coordinates.
   *
   * @return iterator of (x, y) pairs
   */
  override def coords: Iterator[(Int, Int)] =
    Iterator.range(0, height).flatMap(y => Iterator.range(0, width).map(x => (x, y)))

  /**
   * Returns character at coordinates.
   *
   * @param x x coordinate
   * @param y y coordinate
   * @return character at (x, y)
   */
  override def get(x: Int, y: Int): Char = {
    check(x, y);
    data(idx(x, y))
  }
}
