package loader

import modules.loader.RandomImage
import org.scalatest.funsuite.AnyFunSuite

class RandomImageTest extends AnyFunSuite {

  test("load returns Right image with expected dimensions") {
    val src = new RandomImage(4, 3, 123L)
    val res = src.load()

    assert(res.isRight)
    val img = res.toOption.get
    assert(img.width == 4)
    assert(img.height == 3)
  }

  test("same seed produces same image") {
    val src1 = new RandomImage(2, 2, 999L)
    val src2 = new RandomImage(2, 2, 999L)

    val img1 = src1.load().toOption.get
    val img2 = src2.load().toOption.get

    val pixels1 = img1.coords.map { case (x, y) => img1.get(x,y) }.toVector
    val pixels2 = img2.coords.map { case (x, y) => img2.get(x,y) }.toVector

    assert(pixels1 == pixels2)
  }
}

