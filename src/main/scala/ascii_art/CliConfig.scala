package ascii_art

import ascii_art.filters.Filter
import ascii_art.image.Image
import ascii_art.output.Output
import ascii_art.transformation_table.TransformationTable

final case class CliConfig(
  sources: List[Image],
  tables: List[TransformationTable],
  filters: List[Filter],
  outputs: List[Output]
)