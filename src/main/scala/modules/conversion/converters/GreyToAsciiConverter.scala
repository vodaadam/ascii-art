package modules.conversion.converters

import modules.conversion.TransformationTable
import modules.image.{ImageChar, ImageGrey}

/**
 * Converts grey image to ASCII image.
 *
 * @param table transformation table to use
 */
final class GreyToAsciiConverter(table: TransformationTable)
  extends Converter[ImageGrey, ImageChar] {

  /**
   * Converts grey image using table.
   *
   * @param image grey image
   * @return ASCII char image
   */
  override def convert(image: ImageGrey): ImageChar =
    table.mapImage(image)
}
