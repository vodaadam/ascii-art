package modules.conversion.tables

import modules.conversion.image.cell.{Glyph, GreyPixel}

trait LinearTable(scale : Vector[Glyph]) extends TransformationTable {
  /** Scale from darkest to brightest */
  //zavislost davat do konstruktoru

  protected lazy val NumBuckets: Int = scale.length

  def index(g: GreyPixel): Int = {
    val clamped = math.max(0, g.value)
    (clamped * (NumBuckets - 1)) / g.MAX_VALUE
  }

  override def map(g: GreyPixel): Glyph =
    scale(index(g))

}
