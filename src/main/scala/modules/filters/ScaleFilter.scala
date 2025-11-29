package modules.filters

import modules.image.ImageChar

/**
 * Scales ASCII image up or down.
 *
 * @param value scale factor
 */
final class ScaleFilter(val value: Double) extends Filter[ImageChar] {

  require(value > 0.1, s"Scale must be positive and bigger than 0.1, got $value")

  /**
   * Applies scaling to ASCII image.
   *
   * @param img input ASCII image
   * @return scaled image or error
   */
  override def apply(img: ImageChar): Either[FilterError, ImageChar] = {
    if (value >= 1) {
      return upscale(img)
    }
    downscale(img)
  }

  /**
   * Upscales image by factor.
   *
   * @param img input image
   * @return upscaled image or error
   */
  private def upscale(img: ImageChar): Either[FilterError, ImageChar] = {

    val newWidth = (img.width * value).toInt
    val newHeight = (img.height * value).toInt

    if (newWidth * newHeight > 100000000)
      return Left(FilterError.InvalidDimensions(
        "Image is too large after upscaling: " + newWidth + "x" + newHeight + "=" + newWidth * newHeight
      ))

    val builder = Vector.newBuilder[Char]
    builder.sizeHint(newWidth * newHeight)

    var y = 0
    while (y < newHeight) {
      val sy = (y / value).toInt
      var x = 0
      while (x < newWidth) {
        val sx = (x / value).toInt
        builder += img.get(sx, sy)
        x += 1
      }
      y += 1
    }

    Right(new ImageChar(newWidth, newHeight, builder.result()))
  }

  /**
   * Downscales image by factor.
   *
   * @param img input image
   * @return downscaled image or error
   */
  private def downscale(img: ImageChar): Either[FilterError, ImageChar] = {
    val newWidth = (img.width / value).toInt
    val newHeight = (img.height / value).toInt

    if (newWidth <= 0 || newHeight <= 0)
      return Left(FilterError.InvalidDimensions(
        "Image cannot be scaled down to less than 1x1 pixels"
      ))

    val builder = Vector.newBuilder[Char]
    builder.sizeHint(newWidth * newHeight)

    var y = 0
    while (y < newHeight) {
      val sy = (y * value).toInt
      var x = 0
      while (x < newWidth) {
        val sx = (x * value).toInt
        builder += img.get(sx, sy)
        x += 1
      }
      y += 1
    }

    Right(new ImageChar(newWidth, newHeight, builder.result()))
  }
}
