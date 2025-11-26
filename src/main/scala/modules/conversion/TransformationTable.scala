package modules.conversion

import modules.image.{GreyPixel, ImageChar, ImageGrey}


trait TransformationTable {
  protected def map(g: GreyPixel): Char

  def mapImage(image: ImageGrey): ImageChar = {
    val glyphs: Vector[Char] =
      image.coords
        .map { case (x, y) =>
          val grey: GreyPixel = image.get(x, y)
          val ch = map(grey)
          ch
        }
        .toVector

    new ImageChar(image.width, image.height, glyphs)
  }
}
