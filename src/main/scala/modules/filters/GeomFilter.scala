package modules.filters

import modules.conversion.image.ImageChar

trait GeomFilter extends Filter[ImageChar, ImageChar] {
  override def apply(img: ImageChar): ImageChar
}
