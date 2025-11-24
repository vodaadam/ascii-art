package modules.loader

import modules.loader.decoder.{Decoder, DecoderJpg, DecoderPng}
import modules.error_reporter.LoadError
import modules.loader.source.{FromFile, ImageSource, RandomImage}

import java.awt.image.BufferedImage


//smazat cely controller
object ImageLoadController {

  private val defaultDecoders: Seq[Decoder] =
    Seq(new DecoderPng, new DecoderJpg)

  def loadImage(source : ImageSource): Either[LoadError, BufferedImage] = {
//    if(source == null)
//      return Left(LoadError.NullInputSource)
    
    source.load(defaultDecoders.toList)
  }
}
