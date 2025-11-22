package modules.loader

import modules.loader.decoder.{Decoder, DecoderJpg, DecoderPng}
import modules.RawToken
import modules.error_reporter.LoadError
import modules.loader.source.{FromFile, ImageSource, RandomImage}
import java.awt.image.BufferedImage // tady zmeneno

object ImageLoadController {

  private val defaultDecoders: Seq[Decoder] =
    Seq(new DecoderPng, new DecoderJpg)

  def detectSource(tokens: RawToken): Either[LoadError, ImageSource] = {
    val args = tokens.toList

    args.headOption match {
      case Some("--image-random") =>
        Right(RandomImage())

      case Some("--image") =>
        args.lift(1) match {
          case Some(path) => Right(FromFile(path))
          case None => Left(LoadError.DecodeFailed("--image vyžaduje cestu k souboru"))
        }

      case _ =>
        Left(LoadError.MissingImageArg)
    }
  }

  def validate(tokens: RawToken): Either[LoadError, Unit] = {
    val args = tokens.toList

    val imageCount = args.count(_ == "--image")
    val randomCount = args.count(_ == "--image-random")
    val total = imageCount + randomCount

    total match {
      case 0 =>
        Left(LoadError.MissingImageArg)

      case n if n > 1 =>
        Left(LoadError.MultipleImageArgs)

      case 1 =>
        if (randomCount == 1) {
          if (args.length == 1)
            Right(())
          else
            Left(LoadError.DecodeFailed("--image-random nesmí mít žádné další argumenty"))
        } else { // imageCount == 1
          if (args.length == 2)
            Right(())
          else
            Left(LoadError.DecodeFailed("--image musí mít dva argumenty"))
        }
    }
  }

  def loadImage(token: RawToken): Either[LoadError, BufferedImage] = {
    for {
      _ <- validate(token)
      source <- detectSource(token)
      img <- source.load(defaultDecoders.toList) 
    } yield img
  }
}
