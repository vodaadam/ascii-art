package modules.filters.geom_filters

import modules.conversion.image.ImageChar
import modules.conversion.image.cell.Glyph
import modules.error_reporter.FilterError

final class ScaleFilter(override val value: Double) extends GeomFilter {
  private def MAX_SCALE = 10

  override def applyFilter(img: ImageChar): Either[FilterError, ImageChar] = {
    if (img == null)
      return Left(FilterError.NullInputImage)

    if (value > MAX_SCALE)
      return Left(FilterError.ScaleIsTooHigh(
        "Choosen scale is too high: " + value + " > " + MAX_SCALE + " (max allowed)"
      ))
    
    if (value <= 0)
      return Left(FilterError.InvalidScale(
        "Scale must be positive: " + value
      ))

    if (value > 0) {
      return upscale(img)
    }
    downscale(img)
  }

  private def upscale(img: ImageChar): Either[FilterError, ImageChar] = {

    val newWidth = (img.width * value).toInt
    val newHeight = (img.height * value).toInt

    if (newWidth * newHeight > 100000000)
      return Left(FilterError.InvalidDimensions(
        "Image is too large after upscaling: " + newWidth + "x" + newHeight + "=" + newWidth * newHeight
      ))

    val builder = Vector.newBuilder[Glyph]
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

  private def downscale(img: ImageChar): Either[FilterError, ImageChar] = {
    val newWidth = (img.width / value).toInt
    val newHeight = (img.height / value).toInt

    if (newWidth <= 0 || newHeight <= 0)
      return Left(FilterError.InvalidDimensions(
        "Image cannot be scaled down to less than 1x1 pixels"
      ))

    val builder = Vector.newBuilder[Glyph]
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
