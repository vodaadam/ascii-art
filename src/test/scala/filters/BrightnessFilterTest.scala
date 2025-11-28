package modules.filters

import modules.image.{GreyPixel, ImageGrey}
import org.scalatest.funsuite.AnyFunSuite

class BrightnessFilterTest extends AnyFunSuite {

  private def greyImage(width: Int, height: Int, values: Seq[Int]): ImageGrey = {
    require(values.length == width * height, "Values size must match width * height")
    val pixels = values.map(GreyPixel.apply).toVector
    new ImageGrey(width, height, pixels)
  }

  private def valuesOf(img: ImageGrey): Vector[Int] =
    img.coords.map { case (x, y) => img.grey(x, y) }.toVector

  // -------- SUCCESS CASES --------

  test("brightness with delta 0 returns identical image") {
    val img = greyImage(2, 2, Seq(10, 20, 30, 40))
    val filter = new BrightnessFilter(0)

    val resultEither = filter.apply(img)
    assert(resultEither.isRight)

    val result = resultEither.toOption.get
    assert(result.width == img.width)
    assert(result.height == img.height)
    assert(valuesOf(result) == valuesOf(img))
  }

  test("brightness with positive delta increases pixel values (no clamping needed)") {
    val img = greyImage(2, 2, Seq(10, 20, 30, 40))
    val filter = new BrightnessFilter(5)

    val result = filter.apply(img).toOption.get
    assert(valuesOf(result) == Vector(15, 25, 35, 45))
  }

  test("brightness with negative delta decreases pixel values (no clamping needed)") {
    val img = greyImage(2, 2, Seq(50, 60, 70, 80))
    val filter = new BrightnessFilter(-10)

    val result = filter.apply(img).toOption.get
    assert(valuesOf(result) == Vector(40, 50, 60, 70))
  }

  test("brightness keeps original image unchanged (no mutation)") {
    val img = greyImage(2, 2, Seq(10, 20, 30, 40))
    val originalValues = valuesOf(img)
    val filter = new BrightnessFilter(20)

    val _ = filter.apply(img)
    assert(valuesOf(img) == originalValues)
  }

  // -------- EDGE CASES (CLAMPING) --------

  test("brightness clamps values at upper bound 255") {
    val img = greyImage(3, 1, Seq(240, 250, 255))
    val filter = new BrightnessFilter(20)

    val result = filter.apply(img).toOption.get
    assert(valuesOf(result) == Vector(255, 255, 255))
  }

  test("brightness clamps values at lower bound 0") {
    val img = greyImage(3, 1, Seq(0, 5, 10))
    val filter = new BrightnessFilter(-20)

    val result = filter.apply(img).toOption.get
    assert(valuesOf(result) == Vector(0, 0, 0))
  }

  test("brightness with large positive delta still clamps to 255") {
    val img = greyImage(2, 1, Seq(100, 200))
    val filter = new BrightnessFilter(1000)

    val result = filter.apply(img).toOption.get
    assert(valuesOf(result) == Vector(255, 255))
  }

  test("brightness with large negative delta still clamps to 0") {
    val img = greyImage(2, 1, Seq(100, 200))
    val filter = new BrightnessFilter(-1000)

    val result = filter.apply(img).toOption.get
    assert(valuesOf(result) == Vector(0, 0))
  }

  test("brightness preserves image dimensions for arbitrary size") {
    val img = greyImage(3, 4, Seq.fill(12)(100))
    val filter = new BrightnessFilter(10)

    val resultEither = filter.apply(img)
    assert(resultEither.isRight)

    val result = resultEither.toOption.get
    assert(result.width == 3)
    assert(result.height == 4)
    assert(valuesOf(result) == Vector.fill(12)(110))
  }

  // -------- MIXED VALUES EDGE CASE --------

  test("brightness handles mixed low/high values correctly") {
    val img = greyImage(4, 1, Seq(0, 127, 200, 255))
    val filter = new BrightnessFilter(30)

    val result = filter.apply(img).toOption.get
    // 0+30 = 30, 127+30 = 157, 200+30 = 230, 255+30 = 285 -> clamp to 255
    assert(valuesOf(result) == Vector(30, 157, 230, 255))
  }
}
