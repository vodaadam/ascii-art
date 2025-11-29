package ui.detector.table_detector

import modules.conversion.TransformationTable
import modules.ui.UiError
import modules.ui.detector.table_detector.{DensityBucketsDetector, PaulBourkeDetector, TablesDetectorExecutor}
import org.scalatest.funsuite.AnyFunSuite

class TablesDetectorExecutorTest extends AnyFunSuite {

  test("returns first matching table detector") {
    val exec = new TablesDetectorExecutor(
      List(new PaulBourkeDetector, new DensityBucketsDetector)
    )

    val res = exec.detect(List("table", "density"))
    assert(res.isRight)
    assert(res.toOption.get.isInstanceOf[modules.conversion.DensityBucketsTable])
  }

  test("returns NotThisDetector when none matches") {
    val exec = new TablesDetectorExecutor(
      List(new PaulBourkeDetector)
    )

    val res = exec.detect(List("table", "unknown"))
    assert(res.isLeft)
    assert(res.left.toOption.get == UiError.NotThisDetector)
  }
}

