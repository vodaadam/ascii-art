package modules.ui_handler

import modules.RawToken
import modules.conversion.tables.{CustomLinearTable, DensityNonLinearTable, TransformationTable}
import modules.conversion.{ConversionController, PaulBourkeTable}
import modules.error_reporter.{LoadError, UiError}
import modules.loader.source.{FromFile, ImageSource, RandomImage}

object ArgsDetector {
  val tables: List[(String, () => TransformationTable)] = List(
    ("density", () => new DensityNonLinearTable),
    ("paulbourke", () => new PaulBourkeTable)
  )

  def buildConversionController(args: List[String]): Either[UiError, ConversionController] = {
    detectTable(args) match {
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

  def detectTable(args : List[String]): Either[UiError, TransformationTable] = {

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

  private def detectSource(tokens: RawToken): Either[LoadError, ImageSource] = {
    val args = tokens.toList

    args.headOption match {
      case Some("--image-random") if args.size == 1 =>
        Right(RandomImage())

      case Some("--image") =>
        args.lift(1) match {
          case Some(path) if args.size == 2 => Right(FromFile(path))

          case Some(_) => Left(LoadError.InvalidNumberOfArguments(
            "--image takes exactly one argument (e.g. --image rocket.jpg)"
          ))

          case None => Left(LoadError.DecodeFailed(
            "--image requires an image name as argument (e.g. --image rocket.jpg)"
          ))
        }

      case _ =>
        Left(LoadError.InvalidImageArg)
    }
  }

}
