package ascii_art.image.loader

import ascii_art.image.ImageRgb
import ascii_art.image.decoder.Decoder
import ascii_art.ErrorReporter

abstract class ImageParser {
  final def parse(path: String, decoders: List[Decoder]): ImageRgb = {
    val d = pickDecoder(path, decoders).getOrElse(onUnknown(path, decoders))
    d.decode(path)
  }

  /** Choosing decoder based on the image type */
  final def pickDecoder(path: String, decoders: List[Decoder]): Option[Decoder] =
    path match {
      case s if s.lastIndexOf('.') != -1 && s.lastIndexOf('.') < s.length - 1 =>
        val ext = s.substring(s.lastIndexOf('.') + 1).toLowerCase
        decoders.find(_.canHandle(ext))
      case _ => None
    }

  /** No decoder found */
  def onUnknown(path: String, decoders: List[Decoder]): Nothing =
    throw new IllegalArgumentException(ErrorReporter.unknownDecoderMessage(path, decoders))
}