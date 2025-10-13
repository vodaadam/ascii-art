object ErrorReporter {
  def unexpectedValueMessage(arg: String): String =
    s"Unexpected value without preceding parameter: '$arg'. " +
      s"Expected an argument starting with \"--\"."

  def unexpectedValueThrow(arg: String): Nothing =
    throw new IllegalArgumentException(unexpectedValueMessage(arg))
}
