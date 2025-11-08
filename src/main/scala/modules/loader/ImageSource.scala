package modules.loader

import ascii_art.image.ImageRgb

trait ImageSource {
  def load(): ImageRgb
}
