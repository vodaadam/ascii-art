package modules.loader

import modules.image.ImageRgb

/** Source of RGB images. */
trait ImageSource {

  /**
   * Loads image from source.
   *
   * @return RGB image or load error
   */
  def load(): Either[LoadError, ImageRgb]
}
