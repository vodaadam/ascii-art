package modules.filters

import modules.conversion.image.ImageChar

trait GeomFilter extends Filter {
  def apply(img: ImageChar): ImageChar
}
