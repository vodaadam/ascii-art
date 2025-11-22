package modules.conversion.tables

import modules.conversion.image.{ImageChar, ImageGrey}
import modules.conversion.image.cell.{Glyph, GreyPixel}
import modules.error_reporter.ConversionError

trait LinearTable extends TransformationTable {
  /** Stupnice znaků v pořadí od nejtmavšího po nejsvětlejší */
  def scale: Vector[Char]

  private val MaxGrey = 255
  private val NumBuckets = scale.length

  def index(g: GreyPixel): Int = {
    val clamped = math.max(0, math.min(MaxGrey, g.value))
    (clamped * (NumBuckets - 1)) / MaxGrey
  }

  override def map(g: GreyPixel): Char =
    scale(index(g))

  override def mapImage(image: ImageGrey): Either[ConversionError, ImageChar] = {
    if (image == null)
      return Left(ConversionError.NullInputImage)
    if (image.width <= 0 || image.height <= 0)
      return Left(ConversionError.EmptyInputImage)

    val width = image.width
    val height = image.height

    val builder = Vector.newBuilder[Glyph]
    builder.sizeHint(width * height)

    var y = 0
    while (y < height) {
      var x = 0
      while (x < width) {
        val grey: GreyPixel = image.get(x, y)
        val ch = map(grey)
        builder += Glyph(ch)
        x += 1
      }
      y += 1
    }

    Right(new ImageChar(width, height, builder.result()))
  }
}
