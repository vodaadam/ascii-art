package output

import modules.output.ConsoleOutput
import org.scalatest.funsuite.AnyFunSuite

class ConsoleOutputTest extends AnyFunSuite {

  test("output returns Right(())") {
    val out = new ConsoleOutput
    val res = out.output("test")
    assert(res.isRight)
  }
}

