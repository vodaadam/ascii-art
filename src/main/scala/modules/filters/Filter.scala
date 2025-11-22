package modules.filters

import modules.conversion.image.Image

trait Filter[-In <: Image, +Out <: Image] {
  def apply(img: In): Out
}