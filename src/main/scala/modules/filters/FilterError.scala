package modules.filters


sealed trait FilterError extends Error

object FilterError {
  case object InvalidParameterForFilter extends FilterError

  final case class ScaleIsTooHigh(msg: String) extends FilterError
  
  final case class InvalidDimensions(msg: String) extends FilterError
}
