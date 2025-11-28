package modules.image

trait ImagePixel[P] extends Image {

  def mapPixels(f: P => P): ImagePixel[P]
}
