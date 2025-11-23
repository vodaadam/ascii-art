package modules.output

import modules.conversion.image.Image

trait Output[Out] {
  def output(img: Image): Out
}
