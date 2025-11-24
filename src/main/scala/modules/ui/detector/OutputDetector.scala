package modules.ui_handler.detector

import modules.error_reporter.UiError
import modules.output.{ConsoleOutput, FileOutput, Output}

final class OutputDetector extends ArgsDetector[Output] {
  override def detect(args: List[String]): Either[UiError, Output] = args.headOption match {
    case Some("output-console") if args.size == 1 =>
      Right(new ConsoleOutput)

    case Some("output-file") =>
      args.lift(1) match {
        case Some(filePath) if args.size == 2 =>
          Right(new FileOutput(filePath))

        case Some(_) =>
          Left(UiError.InvalidNumberOfArguments(
            "output-file takes exactly one argument (e.g. --output-file text.txt)"
          ))

        case None =>
          Left(UiError.EmptyOutput(
            "output-file requires integer as an argument (e.g. --output-file text.txt)"
          ))
      }


    case _ =>
      Left(UiError.InvalidFilterArg)
  }

}
