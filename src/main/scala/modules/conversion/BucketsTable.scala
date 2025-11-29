package modules.conversion

import modules.image.GreyPixel

/**
 * Transformation table with explicit buckets.
 *
 * @param transformationSpec list of buckets
 */
trait BucketsTable(val transformationSpec: Vector[Bucket]) extends TransformationTable {

  /**
   * Finds bucket index for pixel.
   *
   * @param g grey pixel
   * @return index in transformationSpec
   */
  def index(g: GreyPixel): Int = {
    val grey = math.max(0, g.value)
    val i = transformationSpec.indexWhere(b => grey >= b.start && grey < b.end)
    if (i >= 0) i else transformationSpec.length - 1
  }

  /**
   * Maps pixel to character.
   *
   * @param g grey pixel
   * @return mapped character
   */
  override def map(g: GreyPixel): Char =
    transformationSpec(index(g)).value
}
