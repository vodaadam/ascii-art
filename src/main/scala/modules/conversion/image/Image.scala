package modules.conversion.image

import modules.loader.Image
import modules.loader.cell.Cell

trait Image {
  type Elem <: Cell

  def width: Int

  def height: Int

  def get(x: Int, y: Int): Elem

  def coords: Iterator[(Int, Int)]

  //  def mapGeometry(f: (Int, Int) => (Int, Int), newWidth: Int, newHeight: Int): Image.Aux[Elem]
}

object Image {
  type Aux[E <: Cell] = Image {type Elem = E}
}