package modules.loader

import modules.image.ImageRgb

import java.awt.image.BufferedImage 

trait ImageSource {
  def load(): Either[LoadError, ImageRgb]

}
