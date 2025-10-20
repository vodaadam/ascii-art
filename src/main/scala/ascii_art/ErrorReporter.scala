package ascii_art

import ascii_art.image.decoder.Decoder

object ErrorReporter {
  def unexpectedValueMessage(arg: String): String =
    s"Unexpected value without preceding parameter: '$arg'. " +
      s"Expected an argument starting with \"--\"."

  def unexpectedValueThrow(arg: String): Nothing =
    throw new IllegalArgumentException(unexpectedValueMessage(arg))

  def unknownDecoderMessage(path: String, decoders: List[Decoder]): String = {
    val dot = path.lastIndexOf('.')
    val ext =
      if (dot >= 0 && dot < path.length - 1) path.substring(dot + 1)
      else ""
    val supported = decoders.map(_.name).mkString(", ")

    if (ext.nonEmpty)
      s"Unknown decoder for extension '.$ext' (file: '$path'). Supported decoders: $supported"
    else
      s"File '$path' has no extension. Supported decoders: $supported"
  }

  def unknownDecoderThrow(path: String, decoders: List[Decoder]): Nothing =
    throw new IllegalArgumentException(unknownDecoderMessage(path, decoders))
}

