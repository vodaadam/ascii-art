package modules.ui.model

import modules.conversion.TransformationTable
import modules.filters.Filter
import modules.loader.ImageSource
import modules.output.Output

/** Single UI command from CLI. */
sealed trait UiCommand

object UiCommand {

  /**
   * Use given image source.
   *
   * @param src image source
   */
  final case class UseSource(src: ImageSource) extends UiCommand

  /**
   * Use given table.
   *
   * @param table transformation table
   */
  final case class UseTable(table: TransformationTable) extends UiCommand

  /**
   * Add filter to pipeline.
   *
   * @param filter filter instance
   */
  final case class AddFilter(filter: Filter[?]) extends UiCommand

  /**
   * Add output target.
   *
   * @param output output instance
   */
  final case class AddOutput(output: Output) extends UiCommand
}
