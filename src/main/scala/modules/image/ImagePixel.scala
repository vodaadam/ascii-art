package modules.image

trait ImagePixel extends Image {
  type Elem <: Pixel

  def mapPixels(f: Elem => Elem): ImagePixel
}
