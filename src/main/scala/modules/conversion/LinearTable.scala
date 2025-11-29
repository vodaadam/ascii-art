package modules.conversion

import modules.image.GreyPixel

/**
 * Linear grey-to-char table.
 *
 * @param scale ordered characters scale
 */
class LinearTable(val scale: Vector[Char]) extends TransformationTable {
  require(scale.nonEmpty, "Scale cannot be empty")

  /** Number of buckets in scale. */
  protected lazy val NumBuckets: Int = scale.length

  /**
   * Computes index from grey pixel.
   *
   * @param g grey pixel
   * @return index in scale
   */
  def index(g: GreyPixel): Int = {
    val clamped = math.max(0, g.value)
    (clamped * (NumBuckets - 1)) / g.MAX_VALUE
  }

  /**
   * Maps grey pixel to character.
   *
   * @param g grey pixel
   * @return mapped character
   */
  override def map(g: GreyPixel): Char =
    scale(index(g))
}
