package modules.conversion.converters

import modules.image.ImageChar

final class CharToStringConverter extends Converter[ImageChar, String] {
  override def convert(img: ImageChar): String = {
    val sb = new StringBuilder(img.width * img.height + img.height)

    var y = 0
    while (y < img.height) {
      var x = 0
      while (x < img.width) {
        sb.append(img.get(x, y))
        x += 1
      }
      if (y < img.height - 1) sb.append('\n')
      y += 1
    }

    sb.toString
  }
}
