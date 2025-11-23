package modules.filters

import modules.conversion.image.{ImageChar, ImageGrey}
import modules.conversion.image.cell.{Glyph, GreyPixel}
import modules.error_reporter.FilterError
import modules.filters.geom_filters.ScaleFilter
import modules.filters.tone_filters.{BrightnessFilter, InvertFilter}
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class FiltersTest extends AnyFunSuite with Matchers {

  // ---------------------------
  // Helpers and test doubles
  // ---------------------------


  /** Creates a 4x4 greyscale test image with known pattern. */
  private def createGrey4x4(): ImageGrey = {
    val values = Vector(
      0, 64, 128, 192,
      32, 96, 160, 224,
      16, 80, 144, 208,
      48, 112, 176, 240
    ).map(GreyPixel.apply)

    new ImageGrey(4, 4, values)
  }

  /** Creates a 4x4 ASCII image with letters A..P row by row. */
  private def createChar4x4(): ImageChar = {
    val chars = Vector(
      'A', 'B', 'C', 'D',
      'E', 'F', 'G', 'H',
      'I', 'J', 'K', 'L',
      'M', 'N', 'O', 'P'
    ).map(Glyph.apply)

    new ImageChar(4, 4, chars)
  }

  /** Helper to read greyscale pixel value at (x,y). */
  private def greyAt(img: ImageGrey, x: Int, y: Int): Int =
    img.get(x, y).value

  /** Helper to read glyph char at (x,y). */
  private def charAt(img: ImageChar, x: Int, y: Int): Char =
    img.get(x, y).ch

  // ---------- BrightnessFilter tests ----------------------------------------

  test("BrightnessFilter increases all pixels by positive delta within bounds") {
    val img = createGrey4x4()
    val filter = new BrightnessFilter(10)

    val resultEither = filter(img)
    assert(resultEither.isRight, s"Expected Right, got $resultEither")

    val result = resultEither.right.get

    // Check a few sample pixels
    assert(greyAt(result, 0, 0) == 10)
    assert(greyAt(result, 1, 0) == 74)
    assert(greyAt(result, 3, 3) == 250)
  }

  test("BrightnessFilter supports zero delta (image unchanged)") {
    val img = createGrey4x4()
    val filter = new BrightnessFilter(0)

    val resultEither = filter(img)
    assert(resultEither.isRight)

    val result = resultEither.right.get

    for {
      y <- 0 until 4
      x <- 0 until 4
    } {
      assert(
        greyAt(result, x, y) == greyAt(img, x, y),
        s"Pixel at ($x,$y) should stay the same"
      )
    }
  }

  test("BrightnessFilter clamps pixels to 255 on overflow") {
    val img = new ImageGrey(
      4,
      4,
      Vector.fill(16)(GreyPixel(250))
    )
    val filter = new BrightnessFilter(20)

    val resultEither = filter(img)
    assert(resultEither.isRight)

    val result = resultEither.right.get

    for {
      y <- 0 until 4
      x <- 0 until 4
    } {
      assert(
        greyAt(result, x, y) == 255,
        s"Pixel at ($x,$y) should be clamped to 255"
      )
    }
  }

  test("BrightnessFilter clamps pixels to 0 on underflow") {
    val img = new ImageGrey(
      4,
      4,
      Vector.fill(16)(GreyPixel(5))
    )
    val filter = new BrightnessFilter(-20)

    val resultEither = filter(img)
    assert(resultEither.isRight)

    val result = resultEither.right.get

    for {
      y <- 0 until 4
      x <- 0 until 4
    } {
      assert(
        greyAt(result, x, y) == 0,
        s"Pixel at ($x,$y) should be clamped to 0"
      )
    }
  }

  test("BrightnessFilter returns NullInputImage error for null input via generic apply") {
    val filter = new BrightnessFilter(10)

    val res = filter(null.asInstanceOf[ImageGrey])
    assert(res.isLeft)
    assert(res.left.get == FilterError.NullInputImage)
  }

  test("BrightnessFilter returns InvalidDimensions for zero-sized image") {
    val img = new ImageGrey(0, 0, Vector.empty)
    val filter = new BrightnessFilter(5)

    val res = filter(img)
    assert(res.isLeft)

    res.left.get match {
      case FilterError.InvalidDimensions(msg) =>
        assert(msg.contains("Image dimensions are invalid"))
      case other =>
        fail(s"Expected InvalidDimensions, got $other")
    }
  }

  // ---------- InvertFilter tests -------------------------------------------

  test("InvertFilter inverts 0 to 255 and 255 to 0") {
    val img = new ImageGrey(
      4,
      4,
      Vector(
        GreyPixel(0), GreyPixel(255), GreyPixel(0), GreyPixel(255),
        GreyPixel(255), GreyPixel(0), GreyPixel(255), GreyPixel(0),
        GreyPixel(0), GreyPixel(255), GreyPixel(0), GreyPixel(255),
        GreyPixel(255), GreyPixel(0), GreyPixel(255), GreyPixel(0)
      )
    )

    val filter = new InvertFilter
    val resultEither = filter(img)
    assert(resultEither.isRight)

    val result = resultEither.right.get

    // Check a few positions
    assert(greyAt(result, 0, 0) == 255)
    assert(greyAt(result, 1, 0) == 0)
    assert(greyAt(result, 0, 1) == 0)
    assert(greyAt(result, 1, 1) == 255)
  }

  test("InvertFilter is its own inverse (double inversion returns original)") {
    val img = createGrey4x4()
    val filter = new InvertFilter

    val once = filter(img).right.get
    val twice = filter(once).right.get

    for {
      y <- 0 until 4
      x <- 0 until 4
    } {
      assert(
        greyAt(twice, x, y) == greyAt(img, x, y),
        s"Pixel at ($x,$y) should be equal to original after double inversion"
      )
    }
  }

  test("InvertFilter returns NullInputImage error for null input via generic apply") {
    val filter = new InvertFilter

    val res = filter(null.asInstanceOf[ImageGrey])
    assert(res.isLeft)
    assert(res.left.get == FilterError.NullInputImage)
  }

  // ---------- ScaleFilter tests --------------------------------------------

  test("ScaleFilter with value 2.0 upscales 4x4 ASCII image to 8x8 and duplicates pixels") {
    val img = createChar4x4()
    val filter = new ScaleFilter(2.0)

    val res = filter(img)
    assert(res.isRight, s"Expected Right, got $res")

    val out = res.right.get
    assert(out.width == 8)
    assert(out.height == 8)

    // Check that 2x2 blocks correspond to the original pixel
    // For example:
    // original (0,0) = 'A' -> out(0,0), out(1,0), out(0,1), out(1,1)
    assert(charAt(out, 0, 0) == 'A')
    assert(charAt(out, 1, 0) == 'A')
    assert(charAt(out, 0, 1) == 'A')
    assert(charAt(out, 1, 1) == 'A')

    // original (1,0) = 'B' -> out(2,0), out(3,0), out(2,1), out(3,1)
    assert(charAt(out, 2, 0) == 'B')
    assert(charAt(out, 3, 0) == 'B')
    assert(charAt(out, 2, 1) == 'B')
    assert(charAt(out, 3, 1) == 'B')

    // original (0,1) = 'E' -> out(0,2), out(1,2), out(0,3), out(1,3)
    assert(charAt(out, 0, 2) == 'E')
    assert(charAt(out, 1, 2) == 'E')
    assert(charAt(out, 0, 3) == 'E')
    assert(charAt(out, 1, 3) == 'E')
  }

  test("ScaleFilter returns ScaleIsTooHigh when scale exceeds MAX_SCALE") {
    val img = createChar4x4()
    val filter = new ScaleFilter(11.0) // > MAX_SCALE = 10

    val res = filter(img)
    assert(res.isLeft)

    res.left.get match {
      case FilterError.ScaleIsTooHigh(msg) =>
        assert(msg.contains("Choosen scale is too high"))
      case other =>
        fail(s"Expected ScaleIsTooHigh, got $other")
    }
  }

  test("ScaleFilter returns InvalidScale when scale is zero or negative") {
    val img = createChar4x4()
    val zeroFilter = new ScaleFilter(0.0)
    val negFilter = new ScaleFilter(-1.0)

    val resZero = zeroFilter(img)
    assert(resZero.isLeft)
    resZero.left.get match {
      case FilterError.InvalidScale(msg) =>
        assert(msg.contains("Scale must be positive"))
      case other =>
        fail(s"Expected InvalidScale for scale 0.0, got $other")
    }

    val resNeg = negFilter(img)
    assert(resNeg.isLeft)
    resNeg.left.get match {
      case FilterError.InvalidScale(msg) =>
        assert(msg.contains("Scale must be positive"))
      case other =>
        fail(s"Expected InvalidScale for scale -1.0, got $other")
    }
  }

  test("ScaleFilter returns NullInputImage error for null input via generic apply") {
    val filter = new ScaleFilter(2.0)

    val res = filter(null.asInstanceOf[ImageChar])
    assert(res.isLeft)
    assert(res.left.get == FilterError.NullInputImage)
  }

  test("ScaleFilter returns InvalidDimensions for zero-sized ASCII image") {
    val img = new ImageChar(0, 0, Vector.empty)
    val filter = new ScaleFilter(2.0)

    val res = filter(img)
    assert(res.isLeft)

    res.left.get match {
      case FilterError.InvalidDimensions(msg) =>
        assert(msg.contains("Image dimensions are invalid"))
      case other =>
        fail(s"Expected InvalidDimensions, got $other")
    }
  }

  // ---------- FilterController tests ---------------------------------------

  test("FilterController applies ToneFilter to ImageGrey successfully") {
    val controller = new FilterController
    val img = createGrey4x4()
    val filter = new BrightnessFilter(10)

    val res = controller.applyFilter(filter, img)
    assert(res.isRight)

    res.right.get match {
      case grey: ImageGrey =>
        // Just sanity check one pixel
        assert(greyAt(grey, 0, 0) == greyAt(img, 0, 0) + 10)
      case other =>
        fail(s"Expected ImageGrey, got $other")
    }
  }

  test("FilterController applies InvertFilter to ImageGrey successfully") {
    val controller = new FilterController
    val img = createGrey4x4()
    val filter = new InvertFilter

    val res = controller.applyFilter(filter, img)
    assert(res.isRight)

    res.right.get match {
      case grey: ImageGrey =>
        assert(greyAt(grey, 0, 0) == 255 - greyAt(img, 0, 0))
      case other =>
        fail(s"Expected ImageGrey, got $other")
    }
  }

  test("FilterController applies GeomFilter to ImageChar successfully") {
    val controller = new FilterController
    val img = createChar4x4()
    val filter = new ScaleFilter(2.0)

    val res = controller.applyFilter(filter, img)
    assert(res.isRight)

    res.right.get match {
      case charImg: ImageChar =>
        assert(charImg.width == 8)
        assert(charImg.height == 8)
        assert(charAt(charImg, 0, 0) == 'A')
      case other =>
        fail(s"Expected ImageChar, got $other")
    }
  }

  test("FilterController returns error when applying ToneFilter to ImageChar") {
    val controller = new FilterController
    val img = createChar4x4()
    val filter = new BrightnessFilter(10)

    val res = controller.applyFilter(filter, img)
    assert(res.isLeft)

    res.left.get match {
      case FilterError.InvalidDimensions(msg) =>
        assert(msg.contains("ToneFilter can be applied only to greyscale images"))
      case other =>
        fail(s"Expected InvalidDimensions, got $other")
    }
  }

  test("FilterController returns error when applying GeomFilter to ImageGrey") {
    val controller = new FilterController
    val img = createGrey4x4()
    val filter = new ScaleFilter(2.0)

    val res = controller.applyFilter(filter, img)
    assert(res.isLeft)

    res.left.get match {
      case FilterError.InvalidDimensions(msg) =>
        assert(msg.contains("GeomFilter can be applied only to ASCII images"))
      case other =>
        fail(s"Expected InvalidDimensions, got $other")
    }
  }

  test("FilterController returns error for unsupported filter/image combination") {
    val controller = new FilterController
    val img = createGrey4x4()

    // Dummy filter that is neither ToneFilter nor GeomFilter
    val dummyFilter = new Filter[ImageGrey, ImageGrey] {
      override def applyFilter(i: ImageGrey) =
        Right(i)
    }

    val res = controller.applyFilter(dummyFilter, img)
    assert(res.isLeft)

    res.left.get match {
      case FilterError.InvalidDimensions(msg) =>
        assert(msg.contains("Unsupported filter/image combination"))
      case other =>
        fail(s"Expected InvalidDimensions (unsupported combination), got $other")
    }
  }
}
