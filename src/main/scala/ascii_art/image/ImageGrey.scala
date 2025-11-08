package ascii_art.image

import ascii_art.image.cell.GreyPixel

final case class ImageGrey() extends ImagePixel {
  type Elem <: GreyPixel
  /** 0..255 */
  def grey(x: Int, y: Int): Int
}

