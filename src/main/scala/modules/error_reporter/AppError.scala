package modules.error_reporter

sealed trait AppError

object AppError {
  final case class Ui(e: UiError) extends AppError

  final case class Load(e: LoadError) extends AppError

  final case class Conversion(e: ConversionError) extends AppError

  final case class Filter(e: FilterError) extends AppError

  final case class Output(e: OutputError) extends AppError
}
