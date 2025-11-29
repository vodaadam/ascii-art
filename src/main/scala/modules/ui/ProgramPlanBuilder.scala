package modules.ui

import modules.conversion.TransformationTable
import modules.loader.ImageSource
import modules.output.Output
import modules.ui.model.UiCommand.*
import modules.ui.model.{ProgramPlan, UiCommand}

/** Builds ProgramPlan from detected commands. */
object ProgramPlanBuilder {

  /**
   * Creates plan from commands.
   *
   * @param cmds UI commands
   * @return ProgramPlan or UI error
   */
  def fromCommands(cmds: List[UiCommand]): Either[UiError, ProgramPlan] = {
    val sources = cmds.collect { case UseSource(s) => s }
    val tables = cmds.collect { case UseTable(t) => t }
    val filters = cmds.collect { case AddFilter(f) => f }
    val outputs = cmds.collect { case AddOutput(o) => o }

    val srcEither: Either[UiError, ImageSource] =
      sources match {
        case Nil => Left(UiError.MissingImageSource)
        case s :: Nil => Right(s)
        case _ => Left(UiError.MultipleImageSources)
      }

    val tableEither: Either[UiError, TransformationTable] =
      tables match {
        case Nil => Left(UiError.MissingTable)
        case t :: Nil => Right(t)
        case _ => Left(UiError.MultipleTables)
      }

    val outputsEither: Either[UiError, Vector[Output]] =
      if (outputs.isEmpty) Left(UiError.MissingOutput)
      else Right(outputs.toVector)

    for {
      src <- srcEither
      table <- tableEither
      outs <- outputsEither
    } yield ProgramPlan(
      source = src,
      table = table,
      filters = filters.toVector,
      outputs = outs
    )
  }
}
