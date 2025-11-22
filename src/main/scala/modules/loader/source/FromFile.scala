package modules.loader.source

import modules.RawToken
import modules.error_reporter.LoadError
import modules.error_reporter.LoadError.UnsupportedExtension
import modules.loader.decoder.Decoder

import java.awt.image.BufferedImage
import java.io.File

final case class FromFile(path: String) extends ImageSource {
  override val name: String = "--image"

  override def load(decoders: List[Decoder]): Either[LoadError, BufferedImage] = { // tady zmeneno
    val file = new File(path)
    
    if (!file.exists())
      return Left(LoadError.FileNotFound(path))

    // Find the decoder that can decode the file
    val maybeDecoder = decoders.find(_.canDecode(file))
    val decoder = maybeDecoder.getOrElse {
      return Left(LoadError.UnsupportedExtension(path))
    }

    decoder.decode(file) // tady zmeneno (vrací BufferedImage)
  }
}
