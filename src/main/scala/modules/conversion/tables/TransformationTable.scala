package modules.conversion.tables

import modules.conversion.image.{ImageChar, ImageGrey}
import modules.conversion.image.cell.{Glyph, GreyPixel}
import modules.error_reporter.ConversionError


trait TransformationTable {
  def MaxGrey = 255
  
  def map(g: GreyPixel): Char
  def mapImage(image: ImageGrey): Either[ConversionError, ImageChar] = {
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
