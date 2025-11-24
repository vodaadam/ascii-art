package modules.conversion.image

import modules.conversion.image.cell.Glyph

final class ImageChar(
                       val width: Int,
                       val height: Int,
                       private val data: Vector[Glyph]
                     ) extends Image {
  type Elem = Glyph

  require(width >= 0 && height >= 0, "Invalid dimensions")
  require(data.length == width * height, "Data size mismatch for char image")

  private def idx(x: Int, y: Int): Int = y * width + x

  private def check(x: Int, y: Int): Unit =
    if (x < 0 || y < 0 || x >= width || y >= height)
      throw new IllegalArgumentException(s"Index out of bounds: ($x,$y) for $width x $height")

  override def coords: Iterator[(Int, Int)] =
    Iterator.range(0, height).flatMap(y => Iterator.range(0, width).map(x => (x, y)))
  
  override def get(x: Int, y: Int): Glyph = {
    check(x, y);
    data(idx(x, y))
  }
  

  def mapChars(f: Char => Char): ImageChar = {
    val mapped = data.map(g => Glyph(f(g.ch)))
    new ImageChar(width, height, mapped)
  }

  //temporary
  def render: String = {
    val sb = new StringBuilder(height * (width + 1))
    var y = 0
    while (y < height) {
      var x = 0
      while (x < width) {
        sb.append(get(x, y).ch);
        x += 1
      }
      sb.append('\n');
      y += 1
    }
    sb.toString()
  }
}

