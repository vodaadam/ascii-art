package filters

import modules.filters.{FilterError, ScaleFilter}
import modules.image.ImageChar
import org.scalatest.funsuite.AnyFunSuite

class ScaleFilterTest extends AnyFunSuite {

  private def charImage(width: Int, height: Int, chars: Seq[Char]): ImageChar =
    new ImageChar(width, height, chars.toVector)

  private def rows(img: ImageChar): Vector[String] =
    (0 until img.height).map { y =>
      (0 until img.width).map(x => img.get(x, y)).mkString
    }.toVector

  test("scale constructor rejects non-positive factor") {
    assertThrows[IllegalArgumentException] {
      new ScaleFilter(0.0)
    }
    assertThrows[IllegalArgumentException] {
      new ScaleFilter(-1.0)
    }
  }

  test("upscale by 2") {
    val img = charImage(2, 1, Seq('a', 'b'))
    val filter = new ScaleFilter(2.0)

    val result = filter.apply(img)
    assert(result.isRight)
    val out = result.toOption.get

    assert(out.width == 4)
    assert(out.height == 2)
    val expected = Vector("aabb", "aabb")
    assert(rows(out) == expected)
  }

  test("downscale by 2") {
    val img = charImage(4, 2, "abcdwxyz".toCharArray.toSeq)
    val filter = new ScaleFilter(0.5)

    val result = filter.apply(img)
    assert(result.isRight)
    val out = result.toOption.get

    assert(out.width == 8) // 4 / 0.5 = 8
    assert(out.height == 4) // 2 / 0.5 = 4
  }

  test("downscale results minimum size 1x1") {
    val img = charImage(1, 1, Seq('x'))
    val filter = new ScaleFilter(0.9)

    val result = filter.apply(img)
    assert(result.isRight)
  }

  test("downscale too small returns error") {
    val img = charImage(1, 1, Seq('x'))

    try {
      val filter = new ScaleFilter(0.1)
      val result = filter.apply(img)
      fail("Expected IllegalArgumentException for scale <= 0.1")
    } catch {
      case _: IllegalArgumentException =>
        succeed
    }
  }


  test("upscale too large returns error") {
    val img = charImage(10000, 10000, Vector.fill(10000 * 10000)('x'))
    val filter = new ScaleFilter(2.0)

    val result = filter.apply(img)
    assert(result.isLeft)
    assert(result.left.toOption.get.isInstanceOf[FilterError.InvalidDimensions])
  }
}

