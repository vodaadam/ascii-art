package modules.ui

import modules.ui.UiError
import modules.ui.model.UiCommand.*
import modules.ui.detector.source_detector.SourcesDetectorExecutor
import modules.ui.detector.table_detector.TablesDetectorExecutor
import modules.ui.detector.filter_detector.FiltersDetectorExecutor
import modules.ui.detector.output_detector.OutputsDetectorExecutor
import modules.ui.model.{ProgramPlan, UiCommand}

final class ProgramArgsController(
                                   sources: SourcesDetectorExecutor,
                                   tables: TablesDetectorExecutor,
                                   filters: FiltersDetectorExecutor,
                                   outputs: OutputsDetectorExecutor
                                 ) {

  /**
   * allArgs: for example List(List("image","a.png"), List("table","paulbourke"), List("invert"), ...)
   */
  def parse(rawArgs: List[String]): Either[UiError, ProgramPlan] = {
    for {
      chunks <- ArgsTokenizer.tokenize(rawArgs)
      commands <- collectCommands(chunks)
      plan <- ProgramPlanBuilder.fromCommands(commands)
    } yield plan
  }

  private def collectCommands(allArgs: List[List[String]]): Either[UiError, List[UiCommand]] = {
    allArgs.foldLeft[Either[UiError, List[UiCommand]]](Right(Nil)) {
      case (acc@Left(_), _) => acc // mistake found, we do not continue
      case (Right(cmds), chunk) =>
        detectChunk(chunk).map(cmd => cmds :+ cmd)
    }
  }

  /**
   * From one chunk of arguments makes one UiCommand
   * (source / table / filter / output), or UiError.
   */
  private def detectChunk(chunk: List[String]): Either[UiError, UiCommand] = {

    sources.detect(chunk) match {
      case Right(src) =>
        return Right(UseSource(src))
      case Left(UiError.NotThisDetector) =>
      case Left(e) =>
        return Left(e)
    }

    tables.detect(chunk) match {
      case Right(t) =>
        return Right(UseTable(t))

      case Left(UiError.NotThisDetector) =>
      case Left(e) =>
        return Left(e)
    }

    filters.detect(chunk) match {
      case Right(f) =>
        return Right(AddFilter(f))

      case Left(UiError.NotThisDetector) =>
      case Left(e) =>
        return Left(e)
    }

    outputs.detect(chunk) match {
      case Right(o) =>
        return Right(AddOutput(o))

      case Left(UiError.NotThisDetector) =>
      case Left(e) =>
        return Left(e)
    }

    Left(UiError.UnknownArgument(chunk.mkString(" ")))
  }
}
