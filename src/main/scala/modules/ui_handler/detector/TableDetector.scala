package modules.ui_handler.detector

import modules.RawToken
import modules.conversion.image.Image
import modules.conversion.tables.{CustomLinearTable, DensityNonLinearTable, TransformationTable}
import modules.conversion.{ConversionController, PaulBourkeTable}
import modules.error_reporter.UiError
import modules.filters.{BrightnessFilter, Filter, InvertFilter, ScaleFilter}
import modules.loader.source.{FromFile, ImageSource, RandomImage}

object TableDetector extends ArgsDetector[TransformationTable]{
  val tables: List[(String, () => TransformationTable)] = List(
    ("density", () => new DensityNonLinearTable),
    ("paulbourke", () => new PaulBourkeTable)
  )

  def buildConversionController(args: List[String]): Either[UiError, ConversionController] = {
    detect(args) match {
      case Left(value) =>
        Left(value)
      case Right(value) =>
        Right(ConversionController(value))
    }
  }

  private def chooseFromTables(tableName: String): Either[UiError, TransformationTable] = {
    tables.find(_._1 == tableName) match {
      case Some((_, makeTable)) =>
        Right(makeTable())

      case None =>
        Left(UiError.UnsupportedTransformationTable(
          "Unsupported table name: " + tableName
        ))
    }
  }

  override def detect(args: List[String]): Either[UiError, TransformationTable] = {

    args.headOption match {
      case Some("--custom-table") =>
        args.lift(1) match {
          case Some(table) if args.size == 2 =>
            Right(CustomLinearTable(table.toCharArray.toVector))

          case Some(_) =>
            Left(UiError.InvalidNumberOfArguments(
              "--custom-table takes exactly one argument (e.g. --custom-table \"@%#*+=-:. \")"
            ))

          case None =>
            Left(UiError.EmptyTransformationTable(
              "--custom-table requires a table as argument (e.g. --custom-table \"@%#*+=-:. \")"
            ))
        }

      case Some("--table") =>
        args.lift(1) match {
          case Some(tableName) if args.size == 2 =>
            chooseFromTables(tableName)

          case Some(_) =>
            Left(UiError.InvalidNumberOfArguments(
              "--table takes exactly one argument (e.g. --table PaulBourke)"
            ))

          case None =>
            Left(UiError.EmptyTransformationTable(
              "--table requires a table name as argument (e.g. --table density-nonlinear)"
            ))
        }

      case _ =>
        Left(UiError.MissingTableArg)
    }
  }
}
