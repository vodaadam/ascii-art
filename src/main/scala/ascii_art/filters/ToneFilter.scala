package ascii_art.filters

import ascii_art.image.ImageGrey

trait ToneFilter {
  def applyGrey(img: ImageGrey): ImageGrey
}
