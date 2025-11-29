package loader

import modules.loader.{FromJpg, LoadError}
import org.scalatest.funsuite.AnyFunSuite

import java.io.File
import java.nio.file.{Files, Paths}

class FromJpgTest extends AnyFunSuite {

  private def resourcePath(name: String): String = {
    val url = getClass.getResource("/" + name)
    require(url != null, s"Resource $name not found")
    new File(url.toURI).getAbsolutePath
  }

  test("load valid jpg image from resources") {
    val path = resourcePath("test-img.jpg")
    val src = FromJpg(path)

    val res = src.load()
    assert(res.isRight)

    val img = res.toOption.get
    assert(img.width > 0)
    assert(img.height > 0)
  }

  test("unsupported extension returns UnsupportedExtension") {
    val tmp = Files.createTempFile("test-img", ".png").toFile
    val src = FromJpg(tmp.getAbsolutePath)

    val res = src.load()
    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[LoadError.UnsupportedExtension])
  }

  test("invalid jpg file returns DecodeFailed") {
    val tmp = Files.createTempFile("invalid-jpg", ".jpg")
    Files.writeString(tmp, "not an image")
    val src = FromJpg(tmp.toString)

    val res = src.load()
    assert(res.isLeft)
    assert(res.left.toOption.get.isInstanceOf[LoadError.DecodeFailed])
  }
}

