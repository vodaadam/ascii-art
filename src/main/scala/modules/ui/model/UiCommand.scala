package modules.ui.model

import modules.conversion.TransformationTable
import modules.filters.Filter
import modules.loader.ImageSource
import modules.output.Output
import modules.ui.UiCommand

sealed trait UiCommand

object UiCommand {
  final case class UseSource(src: ImageSource) extends UiCommand
  final case class UseTable(table: TransformationTable) extends UiCommand
  final case class AddFilter(filter: Filter[_]) extends UiCommand
  final case class AddOutput(output: Output) extends UiCommand
}
