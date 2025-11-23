package modules.loader

import modules.error_reporter.LoadError
import modules.loader.source.{ImageSource, FromFile, RandomImage}
import modules.loader.decoder.{Decoder, DecoderPng, DecoderJpg}

import org.scalatest.funsuite.AnyFunSuite

import java.awt.image.BufferedImage
import java.io.File

class ImageControllerTest extends AnyFunSuite {

  // ---------------------------
  // Helpers and test doubles
  // ---------------------------

  /** Fake ImageSource used to unit test ImageLoadController without touching the filesystem. */
  final case class FakeSource(
                               result: Either[LoadError, BufferedImage],
                               var calls: Int = 0,
                               var receivedDecoders: List[Decoder] = Nil
                             ) extends ImageSource {

    override val name: String = "fake"

    override def load(decoders: List[Decoder]): Either[LoadError, BufferedImage] = {
      calls += 1
      receivedDecoders = decoders
      result
    }
  }

  /** Fake Decoder used to control behavior in FromFile tests. */
  final case class FakeDecoder(
                                override val name: String,
                                canDecodeFn: File => Boolean,
                                result: Either[LoadError, BufferedImage]
                              ) extends Decoder {
    override def decode(file: File): Either[LoadError, BufferedImage] = {
      assert(canDecodeFn(file), "decode should be called only on files for which canDecode == true")
      result
    }

    override def canDecode(file: File): Boolean = canDecodeFn(file)
  }

  /** Dummy decoder that should never be used by RandomImage (RandomImage ignores decoders). */
  private object DummyDecoder extends Decoder {
    override val name: String = "dummy"

    override def decode(file: File): Either[LoadError, BufferedImage] =
      Left(LoadError.DecodeFailed("Dummy decoder should never be used for RandomImage"))
  }

  /** Returns a test resource as java.io.File. */
  private def resourceFile(name: String): File = {
    val url = Option(getClass.getResource(s"/$name"))
      .getOrElse(fail(s"Resource $name not found in test/resources"))
    new File(url.toURI)
  }

  /** Returns absolute path to a resource file. */
  private def resourcePath(name: String): String =
    resourceFile(name).getAbsolutePath

  /** Simple dummy image for tests. */
  private def dummyImage(): BufferedImage =
    new BufferedImage(5, 5, BufferedImage.TYPE_INT_RGB)

  // ---------------------------
  // IMAGELOADCONTROLLER TESTS
  // ---------------------------

  test("ImageLoadController.loadImage returns NullInputSource when source == null") {
    val res = ImageLoadController.loadImage(null)

    assert(res == Left(LoadError.NullInputSource))
  }

  test("ImageLoadController.loadImage calls source.load exactly once") {
    val source = FakeSource(Right(dummyImage()))

    val res = ImageLoadController.loadImage(source)

    assert(source.calls == 1, "source.load should be called exactly once")
    assert(res.isRight)
  }

  test("ImageLoadController.loadImage passes default decoders (including PNG and JPG)") {
    val source = FakeSource(Right(dummyImage()))

    val res = ImageLoadController.loadImage(source)

    val decoderNames = source.receivedDecoders.map(_.getClass.getSimpleName)

    assert(source.receivedDecoders.nonEmpty, "ImageSource should receive at least one decoder")
    assert(decoderNames.exists(_.contains("DecoderPng")), "DecoderPng should be present in received decoders")
    assert(decoderNames.exists(_.contains("DecoderJpg")), "DecoderJpg should be present in received decoders")
    assert(res.isRight)
  }

  test("ImageLoadController.loadImage propagates LoadError from ImageSource unchanged") {
    val error: LoadError = LoadError.FileNotFound("whatever.png")
    val source = FakeSource(Left(error))

    val res = ImageLoadController.loadImage(source)

    assert(res == Left(error))
  }

  // ---------------------------
  // FROMFILE TESTS (disk-based ImageSource)
  // ---------------------------

  test("FromFile.load returns FileNotFound when file does not exist") {
    val src = FromFile("totally-does-not-exist-123.png")

    val res = src.load(Nil)

    assert(res == Left(LoadError.FileNotFound("totally-does-not-exist-123.png")))
  }

  test("FromFile.load returns FileNotFound even for an empty path") {
    val src = FromFile("")

    val res = src.load(Nil)

    res match {
      case Left(_: LoadError.FileNotFound) => succeed
      case other => fail(s"Expected FileNotFound, but got: $other")
    }
  }

  test("FromFile.load returns UnsupportedExtension when no decoder can handle the file") {
    val path = resourcePath("test-img.png")
    val src = FromFile(path)

    val decoders: List[Decoder] = List(
      FakeDecoder("jpg", _ => false, Right(dummyImage())) // never supports any file
    )

    val res = src.load(decoders)

    assert(res == Left(LoadError.UnsupportedExtension(path)))
  }

  test("FromFile.load uses the first decoder whose canDecode returns true") {
    val path = resourcePath("test-img.png")
    val src = FromFile(path)

    var firstUsed = false
    var secondUsed = false

    val firstDecoder = FakeDecoder(
      "png",
      _ => {
        firstUsed = true; true
      },
      Right(dummyImage())
    )

    val secondDecoder = FakeDecoder(
      "png",
      _ => {
        secondUsed = true; true
      },
      Right(dummyImage())
    )

    val res = src.load(List(firstDecoder, secondDecoder))

    assert(res.isRight)
    assert(firstUsed, "The first decoder should be used")
    assert(!secondUsed, "The second decoder should not be used if the first one can decode")
  }

  test("FromFile + DecoderPng successfully loads a real PNG resource") {
    val path = resourcePath("test-img.png")
    val src = FromFile(path)

    val res = src.load(List(DecoderPng()))

    res match {
      case Right(img) =>
        assert(img.getWidth > 0 && img.getHeight > 0)
      case Left(err) =>
        fail(s"Expected Right(image), but got error: $err")
    }
  }

  test("FromFile + DecoderJpg successfully loads a real JPG resource") {
    val path = resourcePath("test-img.jpg")
    val src = FromFile(path)

    val res = src.load(List(DecoderJpg()))

    res match {
      case Right(img) =>
        assert(img.getWidth > 0 && img.getHeight > 0)
      case Left(err) =>
        fail(s"Expected Right(image), but got error: $err")
    }
  }

  // ---------------------------
  // RANDOMIMAGE TESTS (generator source)
  // ---------------------------

  test("RandomImage.load always returns Right(BufferedImage)") {
    val src = RandomImage()

    val res = src.load(List(DummyDecoder))

    res match {
      case Right(img) =>
        assert(img.isInstanceOf[BufferedImage])
      case Left(err) =>
        fail(s"Expected Right(image), but got error: $err")
    }
  }

  test("RandomImage has fixed dimensions 128x128") {
    val src = RandomImage()

    val img = src.load(Nil) match {
      case Right(i) => i
      case Left(e) => fail(s"Expected Right(image), but got error: $e")
    }

    assert(img.getWidth == 128)
    assert(img.getHeight == 128)
  }

  test("RandomImage is deterministic (fixed seed – two instances produce the same pixels)") {
    val src1 = RandomImage()
    val src2 = RandomImage()

    val img1 = src1.load(Nil) match {
      case Right(i) => i
      case Left(e) => fail(s"First RandomImage failed: $e")
    }
    val img2 = src2.load(Nil) match {
      case Right(i) => i
      case Left(e) => fail(s"Second RandomImage failed: $e")
    }

    assert(img1.getWidth == img2.getWidth)
    assert(img1.getHeight == img2.getHeight)

    val w = img1.getWidth
    val h = img1.getHeight

    var same = true
    var y = 0
    while (y < h && same) {
      var x = 0
      while (x < w && same) {
        if (img1.getRGB(x, y) != img2.getRGB(x, y)) same = false
        x += 1
      }
      y += 1
    }

    assert(same, "Two RandomImage instances should generate the same image (fixed seed)")
  }

  // ---------------------------
  // DECODERPNG TESTS
  // ---------------------------

  test("DecoderPng.canDecode returns true for .png files") {
    val f = new File("image.png")
    val decoder = DecoderPng()

    assert(decoder.canDecode(f))
  }

  test("DecoderPng.canDecode returns false for non-png extensions") {
    val fJpg = new File("image.jpg")
    val fGif = new File("image.gif")
    val decoder = DecoderPng()

    assert(!decoder.canDecode(fJpg))
    assert(!decoder.canDecode(fGif))
  }

  test("DecoderPng.decode returns UnsupportedExtension when canDecode == false") {
    val fJpg = resourceFile("test-img.jpg")
    val decoder = DecoderPng()

    val res = decoder.decode(fJpg)

    res match {
      case Left(_: LoadError.UnsupportedExtension) => succeed
      case other => fail(s"Expected UnsupportedExtension, but got: $other")
    }
  }

  test("DecoderPng.decode loads a real PNG file from resources") {
    val fPng = resourceFile("test-img.png")
    val decoder = DecoderPng()

    val res = decoder.decode(fPng)

    res match {
      case Right(img) =>
        assert(img.getWidth > 0 && img.getHeight > 0)
      case Left(err) =>
        fail(s"Expected Right(image), but got error: $err")
    }
  }

  // ---------------------------
  // DECODERJPG TESTS
  // ---------------------------

  test("DecoderJpg.canDecode returns true for .jpg files") {
    val f = new File("something.jpg")
    val decoder = DecoderJpg()

    assert(decoder.canDecode(f))
  }

  test("DecoderJpg.canDecode returns false for non-jpg extensions") {
    val fPng = new File("img.png")
    val fGif = new File("img.gif")
    val decoder = DecoderJpg()

    assert(!decoder.canDecode(fPng))
    assert(!decoder.canDecode(fGif))
  }

  test("DecoderJpg.decode returns UnsupportedExtension when canDecode == false") {
    val fPng = resourceFile("test-img.png")
    val decoder = DecoderJpg()

    val res = decoder.decode(fPng)

    res match {
      case Left(_: LoadError.UnsupportedExtension) => succeed
      case other => fail(s"Expected UnsupportedExtension, but got: $other")
    }
  }

  test("DecoderJpg.decode loads a real JPG file from resources") {
    val fJpg = resourceFile("test-img.jpg")
    val decoder = DecoderJpg()

    val res = decoder.decode(fJpg)

    res match {
      case Right(img) =>
        assert(img.getWidth > 0 && img.getHeight > 0)
      case Left(err) =>
        fail(s"Expected Right(image), but got error: $err")
    }
  }
}
