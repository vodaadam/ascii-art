package modules.ui

import modules.ui.UiError
import modules.ui.model.UiCommand.*
import modules.ui.detector.source_detector.SourcesDetectorExecutor
import modules.ui.detector.table_detector.TablesDetectorExecutor
import modules.ui.detector.filter_detector.FiltersDetectorExecutor
import modules.ui.detector.output_detector.OutputsDetectorExecutor
import modules.ui.model.{ProgramPlan, UiCommand}

/**
 * Parses CLI args into ProgramPlan.
 *
 * @param sources source detectors executor
 * @param tables  table detectors executor
 * @param filters filter detectors executor
 * @param outputs output detectors executor
 */
final class ProgramArgsController(
                                   sources: SourcesDetectorExecutor,
                                   tables: TablesDetectorExecutor,
                                   filters: FiltersDetectorExecutor,
                                   outputs: OutputsDetectorExecutor
                                 ) {

  /**
   * Parses raw arguments into plan.
   *
   * @param rawArgs CLI args
   * @return plan or UI error
   */
  def parse(rawArgs: List[String]): Either[UiError, ProgramPlan] = {
    for {
      chunks <- ArgsTokenizer.tokenize(rawArgs)
      commands <- collectCommands(chunks)
      plan <- ProgramPlanBuilder.fromCommands(commands)
    } yield plan
  }

  /**
   * Collects commands from all chunks.
   *
   * @param allArgs tokenized chunks
   * @return list of UI commands or error
   */
  private def collectCommands(allArgs: List[List[String]]): Either[UiError, List[UiCommand]] = {
    allArgs.foldLeft[Either[UiError, List[UiCommand]]](Right(Nil)) {
      case (acc@Left(_), _) => acc // mistake found, we do not continue
      case (Right(cmds), chunk) =>
        detectChunk(chunk).map(cmd => cmds :+ cmd)
    }
  }

  /**
   * Detects single UiCommand from chunk.
   *
   * @param chunk one parameter chunk
   * @return command or UI error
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
