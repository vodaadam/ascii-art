package modules.loader

import ascii_art.image.cell.Glyph

final case class ImageChar() extends Image {
  type Elem <: Glyph

  def char(x: Int, y: Int): Char = ???

  def chars: Iterator[(Int, Int, Char)] = ???

  def mapChars(f: Char => Char): ImageChar = ???
}
