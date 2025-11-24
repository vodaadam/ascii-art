package modules.conversion.image

import modules.conversion.image.cell.Pixel

trait ImagePixel extends Image {
  type Elem <: Pixel

  def mapPixels(f: Elem => Elem): ImagePixel
}
