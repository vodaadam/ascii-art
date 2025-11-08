package ascii_art.image

import ascii_art.image.cell.RgbPixel

final case class ImageRgb() extends ImagePixel {
  type Elem <: RgbPixel

  def r(x: Int, y: Int): Int

  def g(x: Int, y: Int): Int

  def b(x: Int, y: Int): Int

  def rgb(x: Int, y: Int): (Int, Int, Int) = (r(x, y), g(x, y), b(x, y)) // jen convenience

  def toGrey: ImageGrey
}