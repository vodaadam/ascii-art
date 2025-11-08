package ascii_art.image

import ascii_art.image.cell.Pixel

trait ImagePixel extends Image {
  type Elem <: Pixel
  def pixel(x: Int, y: Int): Elem
  def pixels: Iterator[(Int, Int, Elem)]
  def mapPixels(f: Elem => Elem): ImagePixel.Aux[Elem]
}

object ImagePixel {
  type Aux[E <: Pixel] = ImagePixel { type Elem = E }
}