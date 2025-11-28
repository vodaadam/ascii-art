package modules.ui.model

import modules.conversion.TransformationTable
import modules.filters.Filter
import modules.loader.ImageSource
import modules.output.Output

final case class ProgramPlan(
                              source: ImageSource,
                              table: TransformationTable,
                              filters: Vector[Filter[?]],
                              outputs: Vector[Output]
                            )
