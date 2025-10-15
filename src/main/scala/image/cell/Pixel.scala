package image.cell

trait Pixel extends Cell
trait GreyPixel extends Pixel { def v: Int }
trait RgbPixel  extends Pixel { def r: Int; def g: Int; def b: Int }
