package modules.app

import modules.ui.model.ProgramPlan
import modules.loader.LoadError
import modules.filters.{Filter, FilterError}
import modules.image.{Image, ImageGrey, ImageChar}
import modules.conversion.converters._
import modules.output.{Output, OutputError}
import modules.ui.FilterController

/** Core ASCII art pipeline (load, convert, filter, output). */
final case class AsciiArtCore(controller: FilterController) {

  /**
   * Runs full pipeline for given plan.
   *
   * @param plan program configuration
   * @return error message or unit on success
   */
  def run(plan: ProgramPlan): Either[String, Unit] = {
    // load RGB image
    val rgbEither = plan.source.load()

    for {
      rgb <- rgbEither.left.map(renderLoadError)

      // RGB -> GREY
      grey = new RgbToGreyConverter().convert(rgb)

      // filters on GREY image
      greyAfterFilters <- applyGreyFilters(grey, plan.filters)

      // GREY -> ASCII
      ascii = new GreyToAsciiConverter(plan.table).convert(greyAfterFilters)

      // filters on ASCII image
      asciiAfterFilters <- applyAsciiFilters(ascii, plan.filters)

      // ASCII -> String
      text = new CharToStringConverter().convert(asciiAfterFilters)

      // output
      _ <- outputAll(text, plan.outputs)
    } yield ()
  }

  // ------------------ GREY filters------------------

  /**
   * Applies all grey filters.
   *
   * @param grey    input grey image
   * @param filters filters to apply
   * @return filtered grey image or error
   */
  private def applyGreyFilters(
                                grey: ImageGrey,
                                filters: Vector[Filter[?]]
                              ): Either[String, ImageGrey] = {

    filters.foldLeft[Either[String, ImageGrey]](Right(grey)) {
      case (acc@Left(_), _) => acc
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

  /**
   * Applies all ASCII filters.
   *
   * @param ascii   input ASCII image
   * @param filters filters to apply
   * @return filtered ASCII image or error
   */
  private def applyAsciiFilters(
                                 ascii: ImageChar,
                                 filters: Vector[Filter[?]]
                               ): Either[String, ImageChar] = {

    filters.foldLeft[Either[String, ImageChar]](Right(ascii)) {
      case (acc@Left(_), _) => acc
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

  /**
   * Sends text to all outputs.
   *
   * @param text    ASCII art text
   * @param outputs configured outputs
   * @return error message or unit
   */
  private def outputAll(text: String, outputs: Vector[Output]): Either[String, Unit] = {
    outputs.foldLeft[Either[String, Unit]](Right(())) {
      case (acc@Left(_), _) => acc
      case (Right(_), out) =>
        out.output(text) match {
          case Left(err) => Left(renderOutputError(err))
          case Right(_) => Right(())
        }
    }
  }

  // ------------------ ERROR helpers ------------------

  /**
   * Renders load error to message.
   *
   * @param err load error value
   * @return human readable message
   */
  private def renderLoadError(err: LoadError): String = err match {
    case LoadError.FileNotFound(path) => s"File not found: $path"
    case LoadError.UnsupportedExtension(msg) => s"Unsupported extension: $msg"
    case LoadError.DecodeFailed(msg) => s"Could not decode image: $msg"
  }

  /**
   * Renders filter error to message.
   *
   * @param err filter error value
   * @return human readable message
   */
  private def renderFilterError(err: FilterError): String = err match {
    case FilterError.InvalidParameterForFilter =>
      "Filter cannot be applied to this image type or in this position."
    case FilterError.InvalidDimensions(msg) => msg
  }

  /**
   * Renders output error to message.
   *
   * @param err output error value
   * @return human readable message
   */
  private def renderOutputError(err: OutputError): String = err match {
    case OutputError.FilePathExists(msg) => msg
    case OutputError.WriteFailed(msg) => msg
  }
}
