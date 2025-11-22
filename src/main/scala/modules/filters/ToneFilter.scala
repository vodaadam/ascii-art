package modules.filters

import modules.conversion.image.ImageGrey

trait ToneFilter {
  def apply(img: ImageGrey): ImageGrey
}
