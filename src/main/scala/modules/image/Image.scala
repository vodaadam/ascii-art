package modules.image

/** Base image abstraction with size and pixel access. */
trait Image {

  /** Image width in pixels. */
  def width: Int

  /** Image height in pixels. */
  def height: Int

  /**
   * Returns pixel at coordinates.
   *
   * @param x x coordinate
   * @param y y coordinate
   * @return pixel value
   */
  def get(x: Int, y: Int): Any

  /**
   * Iterates over all coordinates.
   *
   * @return iterator of (x, y) pairs
   */
  def coords: Iterator[(Int, Int)]
}
