package modules.conversion.converters

import modules.conversion.TransformationTable
import modules.image.{ImageChar, ImageGrey}

final class GreyToAsciiConverter(table: TransformationTable)
  extends Converter[ImageGrey, ImageChar] {

  override def convert(image: ImageGrey): ImageChar =
    table.mapImage(image)
}
