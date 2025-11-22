package modules.loader

import modules.loader.decoder.{Decoder, DecoderJpg, DecoderPng}
import modules.RawToken
import modules.error_reporter.LoadError
import modules.loader.source.{FromFile, ImageSource, RandomImage}
import java.awt.image.BufferedImage // tady zmeneno

object ImageLoadController {

  private val defaultDecoders: Seq[Decoder] =
    Seq(new DecoderPng, new DecoderJpg)

  private def detectSource(tokens: RawToken): Either[LoadError, ImageSource] = {
    val args = tokens.toList

    args.headOption match {
      case Some("--image-random") if args.size == 1 =>
        Right(RandomImage())

      case Some("--image") =>
        args.lift(1) match {
          case Some(path) if args.size == 2 => Right(FromFile(path))
          
          case Some(_) => Left(LoadError.InvalidNumberOfArguments(
          "--image takes exactly one argument (e.g. --image rocket.jpg)"
          ))
            
          case None => Left(LoadError.DecodeFailed(
            "--image requires an image name as argument (e.g. --image rocket.jpg)"
          ))
        }

      case _ =>
        Left(LoadError.InvalidImageArg)
    }
  }

  def loadImage(token: RawToken): Either[LoadError, BufferedImage] = {
    for {
      source <- detectSource(token)
      img <- source.load(defaultDecoders.toList) 
    } yield img
  }
}
