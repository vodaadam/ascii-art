package ui

import modules.ui.{ArgsTokenizer, UiError}
import org.scalatest.funsuite.AnyFunSuite

class ArgsTokenizerTest extends AnyFunSuite {

  test("tokenizes params with values") {
    val args = List("--image", "a.png", "--table", "paulbourke")
    val res = ArgsTokenizer.tokenize(args)

    assert(res.isRight)
    val chunks = res.toOption.get
    assert(chunks == List(List("image","a.png"), List("table","paulbourke")))
  }

  test("unexpected value at start is error") {
    val args = List("a.png", "--table", "paulbourke")
    val res = ArgsTokenizer.tokenize(args)

    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[UiError.UnexpectedValue])
  }
}

