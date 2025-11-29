package modules.ui.model

import modules.conversion.TransformationTable
import modules.filters.Filter
import modules.loader.ImageSource
import modules.output.Output

/**
 * Full configuration for program run.
 *
 * @param source  image source
 * @param table   ASCII transformation table
 * @param filters filter list
 * @param outputs output targets
 */
final case class ProgramPlan(
                              source: ImageSource,
                              table: TransformationTable,
                              filters: Vector[Filter[?]],
                              outputs: Vector[Output]
                            )
