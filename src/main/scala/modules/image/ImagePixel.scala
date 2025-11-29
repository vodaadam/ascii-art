package modules.image

/**
 * Image with strongly typed pixels.
 *
 * @tparam P pixel type
 */
trait ImagePixel[P] extends Image {

  /**
   * Maps all pixels with function.
   *
   * @param f mapping function
   * @return new image
   */
  def mapPixels(f: P => P): ImagePixel[P]
}
