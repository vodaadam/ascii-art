package modules.conversion.tables

import modules.conversion.image.cell.GreyPixel

trait LinearTable extends TransformationTable {
  /** Scale from darkest to brightest */
  def scale: Vector[Char]

  protected lazy val NumBuckets: Int = scale.length

  def index(g: GreyPixel): Int = {
    val clamped = math.max(0, math.min(MaxGrey, g.value))
    (clamped * (NumBuckets - 1)) / MaxGrey
  }

  override def map(g: GreyPixel): Char =
    scale(index(g))

}
