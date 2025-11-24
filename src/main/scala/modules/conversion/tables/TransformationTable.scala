package modules.conversion.tables

import modules.conversion.image.{ImageChar, ImageGrey}
import modules.conversion.image.cell.{Glyph, GreyPixel}
import modules.error_reporter.ConversionError


trait TransformationTable {
  //smazat 
  //vracet glyph
  def map(g: GreyPixel): Char

  def mapImage(image: ImageGrey): Either[ConversionError, ImageChar] = {
    val width = image.width
    val height = image.height

    val glyphs: Vector[Glyph] =
      image.coords
        .map { case (x, y) =>
          val grey: GreyPixel = image.get(x, y)
          val ch = map(grey)
          Glyph(ch)
        }
        .toVector

    Right(new ImageChar(width, height, glyphs))
  }
}
