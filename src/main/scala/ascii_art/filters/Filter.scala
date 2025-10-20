package ascii_art.filters

import ascii_art.image.Image

trait Filter {
  def apply(image: Image): Image

}
