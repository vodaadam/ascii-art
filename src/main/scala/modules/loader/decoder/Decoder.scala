package modules.loader.decoder

import ascii_art.image.ImageRgb

trait Decoder { 
  def name: String;
  def canHandle(ext:String): Boolean;
  def decode(path:String): ImageRgb
}


