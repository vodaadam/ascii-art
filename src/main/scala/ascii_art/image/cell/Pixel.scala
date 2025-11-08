package ascii_art.image.cell

trait Pixel extends Cell
final case class GreyPixel() extends Pixel { 
  def v: Int 
}
final case class RgbPixel()  extends Pixel {
  def r: Int;
  def g: Int;
  def b: Int 
}
