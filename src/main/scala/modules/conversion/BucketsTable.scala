package modules.conversion

import modules.image.cell.GreyPixel

/** Scale from darkest to brightest */
trait BucketsTable(val transformationSpec: Vector[Bucket]) extends TransformationTable {

  def index(g: GreyPixel): Int = {
    val grey = math.max(0, g.value)
    val i = transformationSpec.indexWhere(b => grey >= b.start && grey < b.end)
    if (i >= 0) i else transformationSpec.length - 1
  }

  override def map(g: GreyPixel): Char =
    transformationSpec(index(g)).value
}
