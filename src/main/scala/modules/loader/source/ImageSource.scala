package modules.loader.source

import modules.error_reporter.LoadError
import modules.loader.decoder.Decoder

import java.awt.image.BufferedImage 

trait ImageSource {
  def name: String
  def load(decoders: List[Decoder]): Either[LoadError, BufferedImage]

}
