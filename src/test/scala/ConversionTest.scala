package modules.conversion

import modules.conversion.image.{ImageRgb, ImageGrey, ImageChar}
import modules.conversion.image.cell.{RgbPixel, GreyPixel, Glyph}
import modules.conversion.tables.{CustomLinearTable, DensityNonLinearTable, LinearTable}
import modules.error_reporter.ConversionError
import modules.error_reporter.ConversionError._

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.EitherValues._

import java.awt.image.BufferedImage

class ConversionControllerSpec extends AnyFunSuite {

  /** Helper: create a tiny 4x4 test BufferedImage with different colors */
  private def create4x4TestImage(): BufferedImage = {
    val img = new BufferedImage(4, 4, BufferedImage.TYPE_INT_RGB)

    // row 0: black, mid gray, white, red
    img.setRGB(0, 0, (0 << 16) | (0 << 8) | 0)
    img.setRGB(1, 0, (128 << 16) | (128 << 8) | 128)
    img.setRGB(2, 0, (255 << 16) | (255 << 8) | 255)
    img.setRGB(3, 0, (255 << 16) | (0 << 8) | 0)

    // row 1: green, blue, yellow, cyan
    img.setRGB(0, 1, (0 << 16) | (255 << 8) | 0)
    img.setRGB(1, 1, (0 << 16) | (0 << 8) | 255)
    img.setRGB(2, 1, (255 << 16) | (255 << 8) | 0)
    img.setRGB(3, 1, (0 << 16) | (255 << 8) | 255)

    // row 2: some arbitrary colors
    img.setRGB(0, 2, (50 << 16) | (100 << 8) | 150)
    img.setRGB(1, 2, (200 << 16) | (50 << 8) | 10)
    img.setRGB(2, 2, (30 << 16) | (200 << 8) | 220)
    img.setRGB(3, 2, (123 << 16) | (10 << 8) | 240)

    // row 3: dark/bright extremes
    img.setRGB(0, 3, (10 << 16) | (10 << 8) | 10)
    img.setRGB(1, 3, (240 << 16) | (240 << 8) | 240)
    img.setRGB(2, 3, (100 << 16) | (50 << 8) | 0)
    img.setRGB(3, 3, (0 << 16) | (50 << 8) | 100)

    img
  }

  /** Helper: create a minimal 1x1 BufferedImage with given RGB */
  private def create1x1Image(r: Int, g: Int, b: Int): BufferedImage = {
    val img = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB)
    img.setRGB(0, 0, (r << 16) | (g << 8) | b)
    img
  }

  // ---------------------------------------------------------------------------
  // Tests for ImageRgb, ImageGrey, ImageChar basic behavior
  // ---------------------------------------------------------------------------

  test("ImageRgb - width, height and get/coords should be consistent") {
    val pixels = Vector(
      RgbPixel(10, 20, 30),
      RgbPixel(40, 50, 60),
      RgbPixel(70, 80, 90),
      RgbPixel(100, 110, 120)
    )
    val img = new ImageRgb(2, 2, pixels)

    assert(img.width == 2)
    assert(img.height == 2)

    // check coords cover all positions exactly once
    val coords = img.coords.toList
    assert(coords.sorted == List((0, 0), (1, 0), (0, 1), (1, 1)).sorted)

    assert(img.get(0, 0) == RgbPixel(10, 20, 30))
    assert(img.get(1, 0) == RgbPixel(40, 50, 60))
    assert(img.get(0, 1) == RgbPixel(70, 80, 90))
    assert(img.get(1, 1) == RgbPixel(100, 110, 120))
  }

  test("ImageGrey - width, height and get/coords should be consistent") {
    val pixels = Vector(
      GreyPixel(0),
      GreyPixel(128),
      GreyPixel(200),
      GreyPixel(255)
    )
    val img = new ImageGrey(2, 2, pixels)

    assert(img.width == 2)
    assert(img.height == 2)

    val coords = img.coords.toList
    assert(coords.sorted == List((0, 0), (1, 0), (0, 1), (1, 1)).sorted)

    assert(img.get(0, 0) == GreyPixel(0))
    assert(img.get(1, 0) == GreyPixel(128))
    assert(img.get(0, 1) == GreyPixel(200))
    assert(img.get(1, 1) == GreyPixel(255))
  }

  test("ImageChar - width, height and get/coords should be consistent") {
    val glyphs = Vector(
      Glyph('A'),
      Glyph('B'),
      Glyph('C'),
      Glyph('D')
    )
    val img = new ImageChar(2, 2, glyphs)

    assert(img.width == 2)
    assert(img.height == 2)

    val coords = img.coords.toList
    assert(coords.sorted == List((0, 0), (1, 0), (0, 1), (1, 1)).sorted)

    assert(img.get(0, 0) == Glyph('A'))
    assert(img.get(1, 0) == Glyph('B'))
    assert(img.get(0, 1) == Glyph('C'))
    assert(img.get(1, 1) == Glyph('D'))
  }

  // ---------------------------------------------------------------------------
  // Tests for Transformation tables (Linear, Non-linear, Custom)
  // ---------------------------------------------------------------------------

  test("LinearTable index should map 0 to first char and 255 to last char") {
    val table = new LinearTable {
      override val scale: Vector[Char] = Vector('X', 'Y', 'Z')
    }

    // 0..127 -> X
    assert(table.map(GreyPixel(0)) == 'X')
    assert(table.map(GreyPixel(1)) == 'X')
    assert(table.map(GreyPixel(127)) == 'X')

    // 128..254 -> Y
    assert(table.map(GreyPixel(128)) == 'Y')
    assert(table.map(GreyPixel(200)) == 'Y')
    assert(table.map(GreyPixel(254)) == 'Y')

    // 255 -> Z
    assert(table.map(GreyPixel(255)) == 'Z')
  }


  test("CustomLinearTable should throw for empty scale") {
    intercept[IllegalArgumentException] {
      new CustomLinearTable(Vector.empty)
    }
  }

  test("CustomLinearTable with 2 chars should map 0..254 to first and 255 to second") {
    val table = new CustomLinearTable(Vector('A', 'B'))
    assert(table.map(GreyPixel(0)) == 'A')
    assert(table.map(GreyPixel(10)) == 'A')
    assert(table.map(GreyPixel(254)) == 'A')
    assert(table.map(GreyPixel(255)) == 'B')
  }

  test("DensityNonLinearTable should respect bucket ranges including edges") {
    val table = new DensityNonLinearTable

    // buckets: (0,10)->'@', (11,25)->'#', ... , (241,255)->' '
    assert(table.map(GreyPixel(0)) == '@')
    assert(table.map(GreyPixel(9)) == '@')
    assert(table.map(GreyPixel(10)) == '#')
    assert(table.map(GreyPixel(11)) == '#')
    assert(table.map(GreyPixel(24)) == '#')
    assert(table.map(GreyPixel(25)) != '#')

    // last bucket + clamping to last bucket
    assert(table.map(GreyPixel(241)) == ' ')
    assert(table.map(GreyPixel(254)) == ' ')
    // not matched, so falls back to last bucket
    assert(table.map(GreyPixel(255)) == ' ')
  }

  test("TransformationTable.mapImage should reject null and empty images") {
    val table = new PaulBourkeTable

    assert(table.mapImage(null) == Left(NullInputImage))

    val emptyGrey = new ImageGrey(0, 0, Vector.empty)
    assert(table.mapImage(emptyGrey) == Left(EmptyInputImage))
  }

  test("TransformationTable.mapImage should map all pixels to glyphs") {
    val table = new CustomLinearTable(Vector('0', '1', '2', '3'))
    val greyPixels = Vector(
      GreyPixel(0),
      GreyPixel(90),
      GreyPixel(170),
      GreyPixel(255)
    )
    val img = new ImageGrey(2, 2, greyPixels)

    val ascii = table.mapImage(img).value

    assert(ascii.width == 2)
    assert(ascii.height == 2)

    val Glyph(c00) = ascii.get(0, 0)
    val Glyph(c10) = ascii.get(1, 0)
    val Glyph(c01) = ascii.get(0, 1)
    val Glyph(c11) = ascii.get(1, 1)

    // Just sanity check: characters must be from the provided scale
    val set = Set(c00, c10, c01, c11)
    assert(set.subsetOf(Set('0', '1', '2', '3')))
  }

  // ---------------------------------------------------------------------------
  // ConversionController.convertToRgb tests
  // ---------------------------------------------------------------------------

  test("convertToRgb should return error for null BufferedImage") {
    val controller = new ConversionController(new PaulBourkeTable)
    val res = controller.convertToRgb(null)
    assert(res.left.value == NullInputImage)
  }

  test("convertToRgb should convert 1x1 BufferedImage into ImageRgb with correct pixel") {
    val controller = new ConversionController(new PaulBourkeTable)
    val img = create1x1Image(10, 20, 30)

    val rgb = controller.convertToRgb(img).value
    assert(rgb.width == 1)
    assert(rgb.height == 1)

    val RgbPixel(r, g, b) = rgb.get(0, 0)
    assert(r == 10)
    assert(g == 20)
    assert(b == 30)
  }

  test("convertToRgb should convert 4x4 BufferedImage and preserve dimensions") {
    val controller = new ConversionController(new PaulBourkeTable)
    val src = create4x4TestImage()

    val rgb = controller.convertToRgb(src).value

    assert(rgb.width == 4)
    assert(rgb.height == 4)
    assert(rgb.coords.size == 16)
  }

  // ---------------------------------------------------------------------------
  // ConversionController.convertToGrey tests
  // ---------------------------------------------------------------------------

  test("convertToGrey should return error for null ImageRgb") {
    val controller = new ConversionController(new PaulBourkeTable)
    val res = controller.convertToGrey(null)
    assert(res.left.value == NullInputImage)
  }

  test("convertToGrey should return error for ImageRgb with non-positive dimensions") {
    val controller = new ConversionController(new PaulBourkeTable)

    val badImg1 = new ImageRgb(0, 1, Vector.empty)
    assert(controller.convertToGrey(badImg1).left.value == EmptyInputImage)

    val badImg2 = new ImageRgb(1, 0, Vector.empty)
    assert(controller.convertToGrey(badImg2).left.value == EmptyInputImage)
  }

  test("convertToGrey should use correct greyscale formula and rounding") {
    val controller = new ConversionController(new PaulBourkeTable)

    // Use a single pixel with known RGB values
    val pixel = RgbPixel(100, 150, 200)
    val rgb = new ImageRgb(1, 1, Vector(pixel))

    val greyImg = controller.convertToGrey(rgb).value

    assert(greyImg.width == 1)
    assert(greyImg.height == 1)

    val GreyPixel(g) = greyImg.get(0, 0)

    // Expected greyscale: round(0.3*R + 0.59*G + 0.11*B)
    val expected = math.round(0.3 * 100 + 0.59 * 150 + 0.11 * 200).toInt
    assert(g == expected)
  }

  test("convertToGrey should clamp greyscale value to 0..255") {
    val controller = new ConversionController(new PaulBourkeTable)

    // Extreme valid RGB values
    val pixels = Vector(
      RgbPixel(0, 0, 0), // pure black -> 0
      RgbPixel(255, 255, 255) // pure white -> 255
    )
    val rgb = new ImageRgb(2, 1, pixels)

    val greyImg = controller.convertToGrey(rgb).value

    val GreyPixel(g0) = greyImg.get(0, 0)
    val GreyPixel(g1) = greyImg.get(1, 0)

    // both must be within 0..255
    assert(g0 >= 0 && g0 <= 255)
    assert(g1 >= 0 && g1 <= 255)

    // and we can even check expected extremes
    assert(g0 == 0)
    assert(g1 == 255)
  }

  // ---------------------------------------------------------------------------
  // ConversionController.convertToAscii tests
  // ---------------------------------------------------------------------------

  test("convertToAscii should return error for null ImageGrey") {
    val controller = new ConversionController(new PaulBourkeTable)
    val res = controller.convertToAscii(null)
    assert(res.left.value == NullInputImage)
  }

  test("convertToAscii should return error for ImageGrey with non-positive dimensions") {
    val controller = new ConversionController(new PaulBourkeTable)

    val empty = new ImageGrey(0, 0, Vector.empty)
    assert(controller.convertToAscii(empty).left.value == EmptyInputImage)
  }

  test("convertToAscii with PaulBourkeTable should keep dimensions and produce glyphs") {
    val controller = new ConversionController(new PaulBourkeTable)

    val grey = new ImageGrey(
      2,
      2,
      Vector(GreyPixel(0), GreyPixel(128), GreyPixel(200), GreyPixel(255))
    )

    val ascii = controller.convertToAscii(grey).value

    assert(ascii.width == 2)
    assert(ascii.height == 2)

    val Glyph(c00) = ascii.get(0, 0)
    val Glyph(c10) = ascii.get(1, 0)
    val Glyph(c01) = ascii.get(0, 1)
    val Glyph(c11) = ascii.get(1, 1)

    // All characters must be from PaulBourke scale
    val bourkeScale = new PaulBourkeTable().scale.toSet
    assert(bourkeScale.contains(c00))
    assert(bourkeScale.contains(c10))
    assert(bourkeScale.contains(c01))
    assert(bourkeScale.contains(c11))
  }

  test("convertToAscii with DensityNonLinearTable should use non-linear buckets") {
    val controller = new ConversionController(new DensityNonLinearTable)

    val grey = new ImageGrey(
      3,
      1,
      Vector(GreyPixel(5), GreyPixel(50), GreyPixel(245))
    )

    val ascii = controller.convertToAscii(grey).value

    val Glyph(c0) = ascii.get(0, 0)
    val Glyph(c1) = ascii.get(1, 0)
    val Glyph(c2) = ascii.get(2, 0)

    assert(c0 == '@') // from first bucket
    assert(c2 == ' ') // from last bucket
    assert(c0 != c1)
    assert(c1 != c2)
  }

  test("convertToAscii with CustomLinearTable should use user scale") {
    val table = new CustomLinearTable(Vector('.', '*'))
    val controller = new ConversionController(table)

    val grey = new ImageGrey(
      3,
      1,
      Vector(GreyPixel(0), GreyPixel(128), GreyPixel(255))
    )

    val ascii = controller.convertToAscii(grey).value

    val Glyph(c0) = ascii.get(0, 0)
    val Glyph(c1) = ascii.get(1, 0)
    val Glyph(c2) = ascii.get(2, 0)

    assert(c0 == '.') // darkest
    assert(c2 == '*') // brightest

    val set = Set(c0, c1, c2)
    assert(set.subsetOf(Set('.', '*')))
  }

  // ---------------------------------------------------------------------------
  // Full pipeline tests: BufferedImage -> ImageRgb -> ImageGrey -> ImageChar
  // ---------------------------------------------------------------------------

  test("full pipeline with PaulBourkeTable on 4x4 image should preserve dimensions") {
    val table = new PaulBourkeTable
    val controller = new ConversionController(table)
    val src = create4x4TestImage()

    val rgb = controller.convertToRgb(src).value
    val grey = controller.convertToGrey(rgb).value
    val ascii = controller.convertToAscii(grey).value

    assert(ascii.width == 4)
    assert(ascii.height == 4)

    // Sanity: all glyphs must be from the PaulBourke table
    val scaleSet = table.scale.toSet
    ascii.coords.foreach { case (x, y) =>
      val Glyph(c) = ascii.get(x, y)
      assert(scaleSet.contains(c))
    }
  }

  test("full pipeline with DensityNonLinearTable on 4x4 image should use non-linear mapping") {
    val table = new DensityNonLinearTable
    val controller = new ConversionController(table)
    val src = create4x4TestImage()

    val rgb = controller.convertToRgb(src).value
    val grey = controller.convertToGrey(rgb).value
    val ascii = controller.convertToAscii(grey).value

    assert(ascii.width == 4)
    assert(ascii.height == 4)

    val chars =
      ascii.coords
        .map { case (x, y) =>
          val Glyph(c) = ascii.get(x, y); c
        }
        .toSet

    // At least two different characters should appear -> non-linear mapping actually used
    assert(chars.size > 1)
  }

  test("full pipeline with CustomLinearTable on 4x4 image should respect user-defined scale") {
    val userScale = Vector(' ', '.', '*', '#')
    val table = new CustomLinearTable(userScale)
    val controller = new ConversionController(table)
    val src = create4x4TestImage()

    val rgb = controller.convertToRgb(src).value
    val grey = controller.convertToGrey(rgb).value
    val ascii = controller.convertToAscii(grey).value

    assert(ascii.width == 4)
    assert(ascii.height == 4)

    val chars =
      ascii.coords
        .map { case (x, y) =>
          val Glyph(c) = ascii.get(x, y); c
        }
        .toSet

    // Only characters from user scale are allowed
    assert(chars.subsetOf(userScale.toSet))
  }
}
