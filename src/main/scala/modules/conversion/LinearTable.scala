package modules.conversion

import modules.image.cell.{Glyph, GreyPixel}

trait LinearTable(val scale: Vector[Glyph]) extends TransformationTable {
  require(scale.nonEmpty, "Scale cannot be empty")

  /** Scale from darkest to brightest */
  protected lazy val NumBuckets: Int = scale.length

  def index(g: GreyPixel): Int = {
    val clamped = math.max(0, g.value)
    (clamped * (NumBuckets - 1)) / g.MAX_VALUE
  }

  override def map(g: GreyPixel): Glyph =
    scale(index(g))
}
