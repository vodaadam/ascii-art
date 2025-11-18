package modules.loader.decoder

import modules.error_reporter.LoadError
import modules.loader.ImageRgb

import java.awt.image.BufferedImage
import java.io.File

trait Decoder {
  def name: String;

  def decode(file : File): Either[LoadError,ImageRgb];

  def canDecode(file: File): Boolean = {
    file.getName.toLowerCase.endsWith(name)
  }
}


