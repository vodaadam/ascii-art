package app

import modules.ui_handler.UiController
import modules.ui_handler.CliConfig
import modules.loader.ImageLoadController
import modules.conversion.ConversionController
import modules.conversion.image.{ImageChar, ImageGrey, ImageRgb}
import modules.conversion.tables.TransformationTable
import modules.filters.FilterController
import modules.filters.tone_filters.ToneFilter
import modules.filters.geom_filters.GeomFilter
import modules.output.{Output, OutputController}
import modules.error_reporter.{AppError, ConversionError, FilterError, LoadError, OutputError, UiError}

import java.awt.image.BufferedImage

/** High-level application orchestrating CLI -> processing pipeline -> outputs. */
final class AsciiArtApplication(
                                 filterController: FilterController,
                                 outputController: OutputController,
                                 uiController: UiController
                               ) {

  /** Entry point for running the whole app. Returns exit code. */
  def run(args: Array[String]): Int = {
    val result: Either[AppError, Unit] = for {
      cfg <- parseConfig(args)
      buffered <- loadSourceImage(cfg)
      finalImage <- processImage(buffered, cfg)
      _ <- runOutputs(cfg, finalImage)
    } yield ()

    result.fold(
      err => {
        printError(err)
        1
      },
      _ => 0
    )
  }


  private def parseConfig(args: Array[String]): Either[AppError, CliConfig] = {
    uiController
      .checkInput(args)
      .left
      .map(AppError.Ui)
  }


  private def loadSourceImage(cfg: CliConfig): Either[AppError, BufferedImage] = {
    val source = cfg.sources.head
    ImageLoadController
      .loadImage(source)
      .left
      .map(AppError.Load)
  }


  private def processImage(buffered: BufferedImage, cfg: CliConfig): Either[AppError, ImageChar] = {
    val conversion = buildConversionController(cfg)

    for {
      rgb <- convertToRgb(conversion, buffered)
      grey <- convertToGrey(conversion, rgb)
      tonedGrey <- applyToneFilters(cfg.toneFilters, grey)
      ascii <- convertToAscii(conversion, tonedGrey)
      finalAscii <- applyGeomFilters(cfg.geomFilters, ascii)
    } yield finalAscii
  }

  private def buildConversionController(cfg: CliConfig): ConversionController = {
    val table: TransformationTable = cfg.tables.head
    new ConversionController(table)
  }

  private def convertToRgb(conversion: ConversionController,
                           img: BufferedImage): Either[AppError, ImageRgb] =
    conversion
      .convertToRgb(img)
      .left
      .map(AppError.Conversion)

  private def convertToGrey(conversion: ConversionController,
                            rgb: ImageRgb): Either[AppError, ImageGrey] =
    conversion
      .convertToGrey(rgb)
      .left
      .map(AppError.Conversion)

  private def convertToAscii(conversion: ConversionController,
                             grey: ImageGrey): Either[AppError, ImageChar] =
    conversion
      .convertToAscii(grey)
      .left
      .map(AppError.Conversion)


  private def applyToneFilters(filters: List[ToneFilter],
                               img: ImageGrey): Either[AppError, ImageGrey] =
    filterController
      .applyToneFilters(filters, img)
      .left
      .map(AppError.Filter)

  private def applyGeomFilters(filters: List[GeomFilter],
                               img: ImageChar): Either[AppError, ImageChar] =
    filterController
      .applyGeomFilters(filters, img)
      .left
      .map(AppError.Filter)


  private def runOutputs(cfg: CliConfig,
                         img: ImageChar): Either[AppError, Unit] = {
    val results: List[Either[OutputError, Unit]] =
      outputController.runAll(cfg.outputs, img)

    val firstFailure = results.collectFirst { case Left(err) => err }

    firstFailure match {
      case Some(err) => Left(AppError.Output(err))
      case None => Right(())
    }
  }


  private def printError(err: AppError): Unit = {
    err match {
      case AppError.Ui(e) =>
        Console.err.println(s"[UI] $e")
      case AppError.Load(e) =>
        Console.err.println(s"[LOAD] $e")
      case AppError.Conversion(e) =>
        Console.err.println(s"[CONVERSION] $e")
      case AppError.Filter(e) =>
        Console.err.println(s"[FILTER] $e")
      case AppError.Output(e) =>
        Console.err.println(s"[OUTPUT] $e")
    }
  }
}
