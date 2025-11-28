package modules.loader

import modules.image.ImageRgb

trait ImageSource {
  def load(): Either[LoadError, ImageRgb]

}
