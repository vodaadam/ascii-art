package ascii_art.image.loader

import ascii_art.image.ImageRgb

trait ImageSource { 
  def load(): ImageRgb 
}
