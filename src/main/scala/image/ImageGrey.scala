package image

import image.cell.GreyPixel

trait ImageGrey extends ImagePixel {
  type Elem <: GreyPixel
  /** 0..255 */
  def grey(x: Int, y: Int): Int
}

