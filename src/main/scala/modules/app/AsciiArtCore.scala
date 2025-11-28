package modules.app

import modules.ui.model.ProgramPlan
import modules.loader.LoadError
import modules.filters.{Filter, FilterError}
import modules.filters.dispatchers._
import modules.image.{Image, ImageGrey, ImageChar}
import modules.conversion.converters._
import modules.conversion.TransformationTable
import modules.output.{Output, OutputError}
import modules.ui.FilterController

final case class AsciiArtCore(controller : FilterController) {

  def run(plan: ProgramPlan): Either[String, Unit] = {
    // load RGB image
    val rgbEither = plan.source.load()

    for {
      rgb   <- rgbEither.left.map(renderLoadError)

      // RGB -> GREY
      grey   = new RgbToGreyConverter().convert(rgb)

      // filters on GREY image
      greyAfterFilters <- applyGreyFilters(grey, plan.filters)

      // GREY -> ASCII 
      ascii  = new GreyToAsciiConverter(plan.table).convert(greyAfterFilters)

      // filters on ASCII image
      asciiAfterFilters <- applyAsciiFilters(ascii, plan.filters)

      // ASCII -> String
      text   = new CharToStringConverter().convert(asciiAfterFilters)

      // output
      _     <- outputAll(text, plan.outputs)
    } yield ()
  }

  // ------------------ GREY filters------------------

  private def applyGreyFilters(
                                grey: ImageGrey,
                                filters: Vector[Filter[_]]
                              ): Either[String, ImageGrey] = {
    

    filters.foldLeft[Either[String, ImageGrey]](Right(grey)) {
      case (acc @ Left(_), _) => acc
      case (Right(img), f) =>
        controller.applyFilter(f, img) match {
          case Right(out: ImageGrey) =>
            Right(out)

          case Right(_: Image) =>
            Left("Internal error: grey filter stage produced non-grey image")

          case Left(FilterError.InvalidParameterForFilter) =>
            Right(img)

          case Left(e) =>
            Left(renderFilterError(e))
        }
    }
  }

  // ------------------ ASCII filters ------------------

  private def applyAsciiFilters(
                                 ascii: ImageChar,
                                 filters: Vector[Filter[_]]
                               ): Either[String, ImageChar] = {
    
    filters.foldLeft[Either[String, ImageChar]](Right(ascii)) {
      case (acc @ Left(_), _) => acc
      case (Right(img), f) =>
        controller.applyFilter(f, img) match {
          case Right(out: ImageChar) =>
            Right(out)

          case Right(_: Image) =>
            Left("Internal error: ascii filter stage produced non-char image")

          case Left(FilterError.InvalidParameterForFilter) =>
            Right(img)

          case Left(e) =>
            Left(renderFilterError(e))
        }
    }
  }

  // ------------------ OUTPUT ------------------

  private def outputAll(text: String, outputs: Vector[Output]): Either[String, Unit] = {
    outputs.foldLeft[Either[String, Unit]](Right(())) {
      case (acc @ Left(_), _) => acc
      case (Right(_), out) =>
        out.output(text) match {
          case Left(err) => Left(renderOutputError(err))
          case Right(_)  => Right(())
        }
    }
  }

  // ------------------ ERROR helpers ------------------

  private def renderLoadError(err: LoadError): String = err match {
    case LoadError.FileNotFound(path)        => s"File not found: $path"
    case LoadError.UnsupportedExtension(msg) => s"Unsupported extension: $msg"
    case LoadError.DecodeFailed(msg)         => s"Could not decode image: $msg"
  }

  private def renderFilterError(err: FilterError): String = err match {
    case FilterError.InvalidParameterForFilter =>
      "Filter cannot be applied to this image type or in this position."
    case FilterError.ScaleIsTooHigh(msg)    => msg
    case FilterError.InvalidDimensions(msg) => msg
  }

  private def renderOutputError(err: OutputError): String = err match {
    case OutputError.FilePathExists(msg) => msg
    case OutputError.WriteFailed(msg)    => msg
  }
}
