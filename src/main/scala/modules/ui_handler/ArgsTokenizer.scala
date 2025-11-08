package modules.ui_handler

import modules.{ErrorReporter, RawToken}

object ArgsTokenizer {
  private val ParamPattern = "^--(.+)".r
  private val ValuePattern = "^(?!--)(.+)".r

  def tokenize(args: Array[String]): Array[RawToken] = {
    import scala.collection.mutable.ArrayBuffer
    val tokens = ArrayBuffer.empty[RawToken]

    for (arg <- args) {
      arg match {
        case ParamPattern(name) =>
          val t = new RawToken
          t.add(name)
          tokens += t
        case ValuePattern(value) =>
          if (tokens.nonEmpty) tokens.last.add(value)
          else ErrorReporter.unexpectedValueThrow(value)
        case _ =>
          ErrorReporter.unexpectedValueThrow(arg)
      }
    }


    tokens.toArray
  }
}