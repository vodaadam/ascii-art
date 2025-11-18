package modules.loader.source

import modules.RawToken
import modules.error_reporter.LoadError
import modules.loader.ImageRgb
import modules.loader.decoder.Decoder


trait ImageSource {
  def name: String
  def load(decoders: List[Decoder]): Either[LoadError,ImageRgb]

  def canLoad(rawToken: RawToken): Boolean = {
    val loadType = rawToken.toList.head
    if(loadType.isEmpty) return false
    if(!loadType.equals(name)) return false 
    true 
  }
}
