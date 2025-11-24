package modules.loader.source

import modules.error_reporter.LoadError
import modules.loader.decoder.Decoder
import java.awt.image.BufferedImage

final case class RandomImage() extends ImageSource {

  private val width = 128
  private val height = 128
  private val seed = 12345L

  override val name: String = "--image-random"

  override def load(decoders: List[Decoder]): Either[LoadError, BufferedImage] = {
    val rnd = new scala.util.Random(seed)

    val img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB)

    var y = 0
    while (y < height) {
      var x = 0
      while (x < width) {
        val r = rnd.nextInt(256)
        val g = rnd.nextInt(256)
        val b = rnd.nextInt(256)
        val rgb = (r << 16) | (g << 8) | b
        img.setRGB(x, y, rgb)
        x += 1
      }
      y += 1
    }

    Right(img)
  }
}
