package modules.loader

import modules.loader.decoder.{Decoder, DecoderJpg, DecoderPng}
import modules.RawToken
import modules.error_reporter.LoadError
import modules.loader.source.{FromFile, ImageSource, RandomImage}

import java.awt.image.BufferedImage

object ImageLoadController {

  private val defaultDecoders: Seq[Decoder] =
    Seq(new DecoderPng, new DecoderJpg)

  def loadImage(source : ImageSource): Either[LoadError, BufferedImage] = {
    if(source == null)
      return Left(LoadError.NullInputSource)
    
    source.load(defaultDecoders.toList)
  }
}
