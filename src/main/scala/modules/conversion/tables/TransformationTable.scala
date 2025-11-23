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

    val width  = image.width
    val height = image.height

    // projdeme všechny souřadnice přes image.coords (Iterator[(Int, Int)])
    val glyphs: Vector[Glyph] =
      image.coords
        .map { case (x, y) =>
          val grey: GreyPixel = image.get(x, y)
          val ch              = map(grey)
          Glyph(ch)
        }
        .toVector

    Right(new ImageChar(width, height, glyphs))
  }
}
