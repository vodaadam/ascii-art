package output

import modules.output.{FileOutput, OutputError}
import org.scalatest.funsuite.AnyFunSuite

import java.nio.file.{Files, Paths}

class FileOutputTest extends AnyFunSuite {

  test("writes file when it does not exist") {
    val tmp = Files.createTempFile("ascii-art-test-", ".txt")
    Files.delete(tmp)
    val path = tmp.toString

    val out = new FileOutput(path)
    val res = out.output("hello")

    assert(res.isRight)
    assert(Files.exists(Paths.get(path)))
  }

  test("returns FilePathExists when file already exists") {
    val tmp = Files.createTempFile("ascii-art-test-exists-", ".txt")
    val path = tmp.toString

    val out = new FileOutput(path)
    val res = out.output("hello")

    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[OutputError.FilePathExists])
  }
}

