package modules.ui_handler

import modules.error_reporter.UiError
import modules.RawToken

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
          else UiError.UnexpectedValue(value)
        case _ =>
          UiError.UnexpectedValue(arg)
      }
    }


    tokens.toArray
  }
}