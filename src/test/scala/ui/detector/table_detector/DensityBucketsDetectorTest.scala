package ui.detector.table_detector

import modules.conversion.DensityBucketsTable
import modules.ui.UiError
import modules.ui.detector.table_detector.DensityBucketsDetector
import org.scalatest.funsuite.AnyFunSuite

class DensityBucketsDetectorTest extends AnyFunSuite {

  test("detect density table") {
    val d = new DensityBucketsDetector
    val res = d.detect(List("table", "density"))
    assert(res.isRight)
    assert(res.toOption.get.isInstanceOf[DensityBucketsTable])
  }

  test("other table name returns NotThisDetector") {
    val d = new DensityBucketsDetector
    val res = d.detect(List("table", "paulbourke"))
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }

  test("invalid args format returns NotThisDetector") {
    val d = new DensityBucketsDetector
    val res = d.detect(List("density"))
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

