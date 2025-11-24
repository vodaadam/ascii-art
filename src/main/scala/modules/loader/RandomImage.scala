package modules.loader

import modules.image.ImageRgb
import modules.image.cell.RgbPixel

final case class RandomImage() extends ImageSource {

  private val width = 128
  private val height = 128
  private val seed = 12345L

  override def load(): Either[LoadError, ImageRgb] = {
    val rnd = new scala.util.Random(seed)

    val pixels: Vector[RgbPixel] =
      Vector.fill(width * height) {
        val r = rnd.nextInt(256)
        val g = rnd.nextInt(256)
        val b = rnd.nextInt(256)
        RgbPixel(r, g, b)
      }

    try {
      Right(new ImageRgb(width, height, pixels))
    } catch {
      // catching require from ImageRgb
      case e: IllegalArgumentException =>
        Left(LoadError.DecodeFailed(e.getMessage))
    }
  }
}
