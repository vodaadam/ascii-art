package modules.ui

/** Splits raw CLI args into parameter chunks. */
object ArgsTokenizer {
  private val ParamPattern = "^--(.+)".r
  private val ValuePattern = "^(?!--)(.+)".r

  /**
   * Tokenizes arguments list.
   *
   * @param args raw CLI args
   * @return list of chunks or UI error
   */
  def tokenize(args: List[String]): Either[UiError, List[List[String]]] = {
    import scala.collection.mutable.ListBuffer

    val chunks = ListBuffer.empty[ListBuffer[String]]
    var error: Option[UiError] = None

    val it = args.iterator
    while (it.hasNext && error.isEmpty) {
      val arg = it.next()
      arg match {
        case ParamPattern(name) =>
          chunks += ListBuffer(name)

        case ValuePattern(value) =>
          if (chunks.nonEmpty) {
            chunks.last += value
          } else {
            error = Some(UiError.UnexpectedValue(value))
          }

        case _ =>
          error = Some(UiError.UnexpectedValue(arg))
      }
    }

    error match {
      case Some(e) => Left(e)
      case None => Right(chunks.map(_.toList).toList)
    }
  }
}
