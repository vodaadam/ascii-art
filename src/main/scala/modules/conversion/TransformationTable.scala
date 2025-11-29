package modules.conversion

import modules.image.{GreyPixel, ImageChar, ImageGrey}

/** Base trait for grey-to-char transformation tables. */
trait TransformationTable {

  /**
   * Maps single grey pixel.
   *
   * @param g grey pixel
   * @return mapped character
   */
  protected def map(g: GreyPixel): Char

  /**
   * Maps whole grey image to ASCII.
   *
   * @param image grey image
   * @return ASCII char image
   */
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
