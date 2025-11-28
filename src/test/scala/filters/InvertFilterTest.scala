package filters

import modules.filters.InvertFilter
import modules.image.{GreyPixel, ImageGrey}
import org.scalatest.funsuite.AnyFunSuite

class InvertFilterTest extends AnyFunSuite {

  private def greyImage(width: Int, height: Int, values: Seq[Int]): ImageGrey = {
    val pixels = values.map(GreyPixel.apply).toVector
    new ImageGrey(width, height, pixels)
  }

  private def valuesOf(img: ImageGrey): Vector[Int] =
    img.coords.map { case (x, y) => img.grey(x, y) }.toVector

  test("invert simple values") {
    val img = greyImage(3, 1, Seq(0, 127, 255))
    val filter = new InvertFilter

    val result = filter.apply(img)
    assert(result.isRight)

    val out = result.toOption.get
    assert(valuesOf(out) == Vector(255, 128, 0))
  }

  test("invert twice returns original") {
    val img = greyImage(2, 2, Seq(10, 20, 30, 40))
    val filter = new InvertFilter

    val once = filter.apply(img).toOption.get
    val twice = filter.apply(once).toOption.get

    assert(valuesOf(twice) == valuesOf(img))
  }

  test("invert does not mutate original") {
    val img = greyImage(1, 3, Seq(10, 50, 100))
    val original = valuesOf(img)
    val filter = new InvertFilter

    val _ = filter.apply(img)
    assert(valuesOf(img) == original)
  }
}

