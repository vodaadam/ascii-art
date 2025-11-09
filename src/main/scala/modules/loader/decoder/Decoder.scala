package modules.loader.decoder

import modules.loader.ImageRgb

import java.awt.image.BufferedImage

trait Decoder { 
  def name: String;
  def decode(src : BufferedImage): ImageRgb
}


