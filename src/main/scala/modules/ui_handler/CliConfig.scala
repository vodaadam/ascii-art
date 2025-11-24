package modules.ui_handler

import modules.conversion.tables.TransformationTable
import modules.conversion.image.{Image, ImageChar, ImageGrey}
import modules.error_reporter.UiError
import modules.filters.Filter
import modules.filters.geom_filters.GeomFilter
import modules.filters.tone_filters.ToneFilter
import modules.loader.source.ImageSource
import modules.output.Output

/** Holds all parsed CLI configuration. */
final case class CliConfig(
                            sources: List[ImageSource] = Nil,
                            outputs: List[Output] = Nil,
                            tables: List[TransformationTable] = Nil,
                            toneFilters: List[ToneFilter] = Nil,
                            geomFilters: List[GeomFilter] = Nil,
                            errors: List[UiError] = Nil
                          )
