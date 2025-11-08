import modules.RawToken
import modules.ui_handler.ArgsTokenizer
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.EitherValues.*
import org.scalatest.matchers.should.Matchers

class ArgsTokenizerSpec extends AnyFunSuite with Matchers {

  /** Pomocník: převede výstup na porovnatelnou strukturu */
  private def asLists(arr: Array[RawToken]): List[List[String]] =
    arr.toList.map(_.toList)

  test("tokenize - empty input yields empty token array") {
    asLists(ArgsTokenizer.tokenize(Array.empty[String])) shouldBe List.empty[List[String]]
  }

  test("tokenize - single param without values") {
    val res = ArgsTokenizer.tokenize(Array("--image"))
    asLists(res) shouldBe List(List("ascii_art/image"))
  }

  test("tokenize - param with one value") {
    val res = ArgsTokenizer.tokenize(Array("--image", "test.jpg"))
    asLists(res) shouldBe List(List("ascii_art/image", "test.jpg"))
  }

  test("tokenize - param with multiple values append to last token") {
    val res = ArgsTokenizer.tokenize(Array("--custom-table", ".:-=+*#%@", "extra"))
    asLists(res) shouldBe List(List("custom-table", ".:-=+*#%@", "extra"))
  }

  test("tokenize - multiple params and values, including flag-like param without value") {
    val res = ArgsTokenizer.tokenize(Array("--image", "a.jpg", "--rotate", "+90", "--invert"))
    asLists(res) shouldBe List(
      List("ascii_art/image", "a.jpg"),
      List("rotate", "+90"),
      List("invert")
    )
  }

  test("tokenize - value before any param throws") {
    assertThrows[Throwable] {
      ArgsTokenizer.tokenize(Array("a.jpg"))
    }
  }

  test("tokenize - empty string argument throws") {
    assertThrows[Throwable] {
      ArgsTokenizer.tokenize(Array(""))
    }
  }

  test("tokenize - bare \"--\" (no name) throws") {
    assertThrows[Throwable] {
      ArgsTokenizer.tokenize(Array("--"))
    }
  }

  test("tokenize - negative numbers are treated as values (do not start with \"--\")") {
    val res = ArgsTokenizer.tokenize(Array("--brightness", "-10"))
    asLists(res) shouldBe List(List("brightness", "-10"))
  }

  test("tokenize - dashed parameter names are captured as one name") {
    val res = ArgsTokenizer.tokenize(Array("--output-file", "out.txt"))
    asLists(res) shouldBe List(List("output-file", "out.txt"))
  }

  test("tokenize - value that starts with \"--\" begins a new parameter (previous can be valueless)") {
    val res = ArgsTokenizer.tokenize(Array("--table", "--invert"))
    asLists(res) shouldBe List(
      List("table"),
      List("invert")
    )
  }

  test("tokenize - repeated params each create their own token") {
    val res = ArgsTokenizer.tokenize(Array("--flip", "x", "--flip", "y"))
    asLists(res) shouldBe List(
      List("flip", "x"),
      List("flip", "y")
    )
  }

  test("tokenize - complex mix preserves order and grouping") {
    val res = ArgsTokenizer.tokenize(Array(
      "--image", "test.png",
      "--scale", "0.25",
      "--rotate", "-180",
      "--table", "bourke-small",
      "--output-console"
    ))
    asLists(res) shouldBe List(
      List("ascii_art/image", "test.png"),
      List("scale", "0.25"),
      List("rotate", "-180"),
      List("table", "bourke-small"),
      List("output-console")
    )
  }

  test("tokenize - non-ASCII dash (em dash) does not match and should throw (robustness)") {
    // „—rotate“ začíná em-dash, ne dvěma minusy
    assertThrows[Throwable] {
      ArgsTokenizer.tokenize(Array("—rotate"))
    }
  }
}
