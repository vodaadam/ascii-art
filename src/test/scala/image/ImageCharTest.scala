package image

import modules.image.ImageChar
import org.scalatest.funsuite.AnyFunSuite

class ImageCharTest extends AnyFunSuite {

  test("constructor checks dimensions vs data size") {
    assertThrows[IllegalArgumentException] {
      new ImageChar(2, 2, Vector('a', 'b', 'c'))
    }
  }

  test("get returns correct character") {
    val img = new ImageChar(2, 2, Vector('a', 'b', 'c', 'd'))

    assert(img.get(0, 0) == 'a')
    assert(img.get(1, 0) == 'b')
    assert(img.get(0, 1) == 'c')
    assert(img.get(1, 1) == 'd')
  }

  test("get out of bounds throws") {
    val img = new ImageChar(1, 1, Vector('x'))
    assertThrows[IllegalArgumentException] {
      img.get(1, 0)
    }
    assertThrows[IllegalArgumentException] {
      img.get(0, 1)
    }
  }

  test("coords iterates all coordinates") {
    val img = new ImageChar(2, 2, Vector('a', 'b', 'c', 'd'))
    val coords = img.coords.toSet
    assert(coords == Set((0,0),(1,0),(0,1),(1,1)))
  }
}

