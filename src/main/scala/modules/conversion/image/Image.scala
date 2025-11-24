package modules.conversion.image

//presunout vys 
import modules.conversion.image.cell.Cell

trait Image {
  type Elem <: Cell

  def width: Int

  def height: Int

  def get(x: Int, y: Int): Elem

  def coords: Iterator[(Int, Int)]

}

//smazat at neni instance of 
//object Image {
//  type Aux[E <: Cell] = Image {type Elem = E}
//}