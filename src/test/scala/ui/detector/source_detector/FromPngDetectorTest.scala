package ui.detector.source_detector

import modules.loader.FromPng
import modules.ui.UiError
import modules.ui.detector.source_detector.FromPngDetector
import org.scalatest.funsuite.AnyFunSuite

class FromPngDetectorTest extends AnyFunSuite {

  test("detects png image with lowercase extension") {
    // Arrange
    val detector = new FromPngDetector
    val args = List("image", "test.png")

    // Act
    val res = detector.detect(args)

    // Assert
    assert(res.isRight)
    val src = res.toOption.get
    assert(src.isInstanceOf[FromPng])
    assert(src.asInstanceOf[FromPng].path == "test.png")
  }

  test("detects png image with uppercase extension") {
    val detector = new FromPngDetector
    val args = List("image", "TEST.PNG")

    val res = detector.detect(args)

    assert(res.isRight)
    val src = res.toOption.get
    assert(src.isInstanceOf[FromPng])
    assert(src.asInstanceOf[FromPng].path == "TEST.PNG")
  }

  test("non-png extension returns NotThisDetector") {
    val detector = new FromPngDetector
    val args = List("image", "test.jpg")

    val res = detector.detect(args)

    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }

  test("missing path returns EmptySource") {
    val detector = new FromPngDetector
    val args = List("image")

    val res = detector.detect(args)

    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[UiError.EmptySource])
  }

  test("different first argument returns NotThisDetector") {
    val detector = new FromPngDetector
    val args = List("table", "density")

    val res = detector.detect(args)

    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

