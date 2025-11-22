package modules.loader.decoder

import modules.error_reporter.LoadError
import java.awt.image.BufferedImage // tady zmeneno
import java.io.File
import javax.imageio.ImageIO

final case class DecoderJpg() extends Decoder {
  override val name: String = "jpg"

  override def decode(file: File): Either[LoadError, BufferedImage] = { 
    if (!canDecode(file)) {
      return Left(LoadError.UnsupportedExtension(file.getName))
    }

    val imageBuffered = ImageIO.read(file)

    if (imageBuffered == null)
      Left(LoadError.DecodeFailed(s"Soubor ${file.getName} se nepodařilo načíst jako JPG")) 
    else
      Right(imageBuffered)
  }
}
