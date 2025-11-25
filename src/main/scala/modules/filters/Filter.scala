package modules.filters

import modules.image.Image

trait Filter[I <: Image] {
  def apply(img: I): Either[FilterError, I]
}

