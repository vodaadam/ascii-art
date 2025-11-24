package modules.conversion

import modules.image.cell.{Cell, Glyph, GreyPixel}
import modules.image.{ImageChar, ImageGrey}


trait TransformationTable {
  def map(g: GreyPixel): Glyph

  def mapImage(image: ImageGrey): Either[ConversionError, ImageChar] = {
    val glyphs: Vector[Glyph] =
      image.coords
        .map { case (x, y) =>
          val grey: GreyPixel = image.get(x, y)
          val ch = map(grey)
          ch
        }
        .toVector

    Right(new ImageChar(image.width, image.height, glyphs))
  }
}
