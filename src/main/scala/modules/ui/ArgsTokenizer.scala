package modules.ui

object ArgsTokenizer {
  private val ParamPattern = "^--(.+)".r
  private val ValuePattern = "^(?!--)(.+)".r

  def tokenize(args: List[String]): Either[UiError, List[List[String]]] = {
    import scala.collection.mutable.ListBuffer

    val chunks = ListBuffer.empty[ListBuffer[String]]

    for (arg <- args) {
      arg match {
        case ParamPattern(name) =>
          chunks += ListBuffer(name)

        case ValuePattern(value) =>
          if (chunks.nonEmpty) {
            chunks.last += value
          } else {
            return Left(UiError.UnexpectedValue(value))
          }

        case _ =>
          return Left(UiError.UnexpectedValue(arg))
      }
    }

    Right(chunks.map(_.toList).toList)
  }
}
}