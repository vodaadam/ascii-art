package modules.loader.source

import modules.RawToken
import modules.error_reporter.LoadError
import modules.loader.decoder.Decoder

import java.awt.image.BufferedImage // tady zmeneno

trait ImageSource {
  def name: String
  def load(decoders: List[Decoder]): Either[LoadError, BufferedImage] // tady zmeneno}

}
