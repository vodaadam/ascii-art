package modules.loader

import modules.image.{ImageRgb, RgbPixel}

/**
 * Random RGB image generator.
 *
 * @param width  image width
 * @param height image height
 * @param seed   random seed
 */
final class RandomImage(private val width: Int,
                        private val height: Int,
                        private val seed: Long
                       ) extends ImageSource {

  /**
   * Generates random image.
   *
   * @return random RGB image or error
   */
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
