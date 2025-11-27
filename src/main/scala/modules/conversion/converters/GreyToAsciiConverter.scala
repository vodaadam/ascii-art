package modules.conversion.converters

import modules.image.{ImageGrey, ImageChar}

final class GreyToAsciiConverter(table: TransformationTable)
  extends Converter[ImageGrey, ImageChar] {

  override def convert(image: ImageGrey): ImageChar =
    table.mapImage(image)
}
