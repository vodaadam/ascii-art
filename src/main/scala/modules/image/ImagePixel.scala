package modules.image

import modules.image.cell.Pixel

trait ImagePixel extends Image {
  type Elem <: Pixel

  def mapPixels(f: Elem => Elem): ImagePixel
}
