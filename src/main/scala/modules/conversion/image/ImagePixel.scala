package modules.conversion.image

import modules.conversion.image.Image
import modules.loader.ImagePixel
import modules.loader.cell.Pixel

trait ImagePixel extends Image {
  type Elem <: Pixel

  def mapPixels(f: Elem => Elem): ImagePixel.Aux[Elem]
}

object ImagePixel {
  type Aux[E <: Pixel] = ImagePixel {type Elem = E}
}