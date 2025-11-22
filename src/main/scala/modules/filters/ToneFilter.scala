package modules.filters

import modules.conversion.image.ImageGrey

trait ToneFilter extends Filter[ImageGrey, ImageGrey] {
  override def apply(img: ImageGrey): ImageGrey
}
