package modules.filters

/** Error ADT for filters. */
sealed trait FilterError extends Error

object FilterError {

  /** Filter cannot work with given parameters. */
  case object InvalidParameterForFilter extends FilterError
  

  /**
   * Invalid resulting image dimensions.
   *
   * @param msg description
   */
  final case class InvalidDimensions(msg: String) extends FilterError
}
