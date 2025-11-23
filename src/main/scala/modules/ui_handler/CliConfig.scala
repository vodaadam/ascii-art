package modules.ui_handler

import modules.conversion.tables.TransformationTable
import modules.conversion.image.Image
import modules.error_reporter.UiError
import modules.filters.Filter
import modules.loader.source.ImageSource

/** Holds all parsed CLI configuration. */
final case class CliConfig(
                            sources: List[ImageSource] = Nil,
                            outputs: List[String] = Nil,
                            tables: List[TransformationTable] = Nil,
                            filters: List[Filter[_ <: Image, _ <: Image]] = Nil,
                            errors: List[UiError] = Nil
                          )
