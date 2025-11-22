package modules.conversion

import modules.RawToken
import modules.conversion.image.{ImageChar, ImageGrey, ImageRgb}
import modules.error_reporter.{ConversionError, LoadError}
import modules.error_reporter.ConversionError.*
import modules.conversion.image.cell.RgbPixel
import modules.conversion.tables.{CustomLinearTable, DensityNonLinearTable, TransformationTable}
import modules.loader.source.ImageSource

import java.awt.image.BufferedImage

class ConversionController {

  private def chooseFromExistingsTable(tableName: String): Either[ConversionError, TransformationTable] = {
    tableName.toLowerCase.trim match {
      case "density" | "density-nonlinear" | "densitytable" =>
        Right(new DensityNonLinearTable)

      case "paulbourke" | "paul_bourke" | "paul-bourke" =>
        Right(new PaulBourkeTable)

      case _ =>
        Left(ConversionError.UnsupportedTransformationTable(
          "Unsupported table name: "+ tableName
        ))
    }
  }

  private def detectTable(tokens: RawToken): Either[ConversionError, TransformationTable] = {
    val args = tokens.toList

    args.headOption match {
      case Some("--custom-table") =>
        args.lift(1) match {
          case Some(table) if args.size == 2 =>
            Right(CustomLinearTable(table.toCharArray.toVector))

          case Some(_) =>
            Left(ConversionError.InvalidNumberOfArguments(
              "--custom-table takes exactly one argument (e.g. --custom-table \"@%#*+=-:. \")"
            ))

          case None =>
            Left(ConversionError.EmptyTransformationTable(
              "--custom-table requires a table as argument (e.g. --custom-table \"@%#*+=-:. \")"
            ))
        }

      case Some("--table") =>
        args.lift(1) match {
          case Some(tableName) if args.size == 2 =>
            chooseFromExistingsTable(tableName)

          case Some(_) =>
            Left(ConversionError.InvalidNumberOfArguments(
              "--table takes exactly one argument (e.g. --table PaulBourke)"
            ))
            
          case None =>
            Left(ConversionError.EmptyTransformationTable(
              "--table requires a table name as argument (e.g. --table density-nonlinear)"
            ))
        }

      case _ =>
        Left(ConversionError.MissingTableArg)
    }
  }


  def convertToRgb(img: BufferedImage): Either[ConversionError, ImageRgb] = {
    if (img == null)
      return Left(NullInputImage)

    val width  = img.getWidth
    val height = img.getHeight

    if (width <= 0 || height <= 0)
      return Left(EmptyInputImage)

    val pixelsBuilder = Vector.newBuilder[RgbPixel]
    pixelsBuilder.sizeHint(width * height)

    var y = 0
    while (y < height) {
      var x = 0
      while (x < width) {
        val rgb = img.getRGB(x, y)
        val r = (rgb >> 16) & 0xff
        val g = (rgb >> 8) & 0xff
        val b = rgb & 0xff
        pixelsBuilder += RgbPixel(r, g, b)
        x += 1
      }
      y += 1
    }

    val pixels = pixelsBuilder.result()
    Right(new ImageRgb(width, height, pixels))
  }

  def convertToGrey(img: ImageRgb): Either[ConversionError, ImageGrey] = {
    if (img == null)
      return Left(NullInputImage)
    if (img.width <= 0 || img.height <= 0)
      return Left(EmptyInputImage)

    Right(img.toGrey)  
  }

  def convertToAscii(img: ImageGrey, token : RawToken): Either[ConversionError, ImageChar] = {
    for {
      table <- detectTable(token)
      img <- table.mapImage(img)
    } yield img
  }
}
