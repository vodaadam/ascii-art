package modules.conversion.tables

import modules.conversion.image.cell.GreyPixel
//prejmenovat na bucketsTable

trait NonlinearTable extends TransformationTable {
  /** Scale from darkest to brightest */
  def buckets: Vector[Bucket]

  def index(g: GreyPixel): Int = {
    val grey = math.max(0, g.value)
    val i = buckets.indexWhere(b => grey >= b.start && grey < b.end)
    if (i >= 0) i else buckets.length - 1
  }

  override def map(g: GreyPixel): Char =
    buckets(index(g)).value
  
}
