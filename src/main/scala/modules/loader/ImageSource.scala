package modules.loader

import modules.loader.ImageRgb

trait ImageSource {
  def load(): ImageRgb
}
