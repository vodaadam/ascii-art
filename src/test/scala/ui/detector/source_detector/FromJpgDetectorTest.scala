package ui.detector.source_detector

import modules.loader.FromJpg
import modules.ui.UiError
import modules.ui.detector.source_detector.FromJpgDetector
import org.scalatest.funsuite.AnyFunSuite

class FromJpgDetectorTest extends AnyFunSuite {

  test("detects jpg image with lowercase extension") {
    // Arrange
    val detector = new FromJpgDetector
    val args = List("image", "test.jpg")

    // Act
    val res = detector.detect(args)

    // Assert
    assert(res.isRight)
    val src = res.toOption.get
    assert(src.isInstanceOf[FromJpg])
    assert(src.asInstanceOf[FromJpg].path == "test.jpg")
  }

  test("detects jpg image with uppercase extension") {
    val detector = new FromJpgDetector
    val args = List("image", "TEST.JPG")

    val res = detector.detect(args)

    assert(res.isRight)
    val src = res.toOption.get
    assert(src.isInstanceOf[FromJpg])
    assert(src.asInstanceOf[FromJpg].path == "TEST.JPG")
  }

  test("non-jpg extension returns NotThisDetector") {
    val detector = new FromJpgDetector
    val args = List("image", "test.png")

    val res = detector.detect(args)

    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }

  test("missing path returns EmptySource") {
    val detector = new FromJpgDetector
    val args = List("image")

    val res = detector.detect(args)

    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[UiError.EmptySource])
  }

  test("different first argument returns NotThisDetector") {
    val detector = new FromJpgDetector
    val args = List("table", "paulbourke")

    val res = detector.detect(args)

    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

