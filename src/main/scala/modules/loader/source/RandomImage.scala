package modules.loader.source

import modules.error_reporter.LoadError
import modules.loader.*
import modules.loader.cell.RgbPixel
import modules.loader.decoder.Decoder

final case class RandomImage() extends ImageSource {

  private val width  = 128
  private val height = 128
  private val seed   = 12345L

  override val name: String = "--image-random"
  
  override def load(decoders: List[Decoder]): Either[LoadError, ImageRgb] = {
    val rnd = new scala.util.Random(seed)

    val pixels = Vector.fill(width * height) {
      RgbPixel(
        rnd.nextInt(256),
        rnd.nextInt(256),
        rnd.nextInt(256)
      )
    }

    Right(new ImageRgb(width, height, pixels))
  }
}
