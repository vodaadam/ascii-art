package modules.conversion

import modules.conversion.image.{ImageChar, ImageGrey, ImageRgb}

import java.io.File

class ConversionController {
  def convertToRgb(img: File): ImageRgb = ???

  def convertToGrey(img: ImageRgb): ImageGrey = ???

  def convertToAscii(img: ImageGrey): ImageChar = ???
}
