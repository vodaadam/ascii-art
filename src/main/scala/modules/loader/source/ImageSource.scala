package modules.loader.source

import modules.error_reporter.LoadError
import modules.loader.decoder.Decoder

import java.awt.image.BufferedImage 

trait ImageSource {
  //smazat jmeno 
  def name: String
  def load(decoders: List[Decoder]): Either[LoadError, ImageRgb]

}


class ImageIoSource 

class JpgImageSource(path: String) extends ImageIoSource{
  override val name: String = "--image"
}
