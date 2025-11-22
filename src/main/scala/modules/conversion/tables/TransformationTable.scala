package modules.conversion.tables

import modules.conversion.image.{ImageChar, ImageGrey}
import modules.conversion.image.cell.GreyPixel
import modules.error_reporter.ConversionError


trait TransformationTable {
  def map(g: GreyPixel): Char
  def mapImage(image : ImageGrey): Either[ConversionError,ImageChar]
}
