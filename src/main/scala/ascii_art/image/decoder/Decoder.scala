package ascii_art.image.decoder

import ascii_art.image.ImageRgb

trait Decoder { 
  def name: String;
  def canHandle(ext:String): Boolean;
  def decode(path:String): ImageRgb
}


