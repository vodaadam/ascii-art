package loader

import modules.loader.{FromPng, LoadError}
import org.scalatest.funsuite.AnyFunSuite

import java.io.File
import java.nio.file.{Files, Paths}

class FromPngTest extends AnyFunSuite {

  private def resourcePath(name: String): String = {
    val url = getClass.getResource("/" + name)
    require(url != null, s"Resource $name not found")
    new File(url.toURI).getAbsolutePath
  }

  test("load valid png image from resources") {
    val path = resourcePath("test-img.png")
    val src = FromPng(path)

    val res = src.load()
    assert(res.isRight)

    val img = res.toOption.get
    assert(img.width > 0)
    assert(img.height > 0)
  }

  test("unsupported extension returns UnsupportedExtension") {
    val tmp = Files.createTempFile("test-img", ".jpg").toFile
    val src = FromPng(tmp.getAbsolutePath)

    val res = src.load()
    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[LoadError.UnsupportedExtension])
  }

  test("invalid png file returns DecodeFailed") {
    val tmp = Files.createTempFile("invalid-png", ".png")
    Files.writeString(tmp, "not an image")
    val src = FromPng(tmp.toString)

    val res = src.load()
    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[LoadError.DecodeFailed])
  }
}

