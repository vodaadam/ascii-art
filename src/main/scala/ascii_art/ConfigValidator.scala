package ascii_art

import ascii_art.filters.Filter
import ascii_art.image.Image
import ascii_art.transformation_table.TransformationTable

class ConfigValidator {
  
  private var filters: List[Filter] = List.empty[Filter]
  private var images: List[Image] = List.empty[Image]
  private var transformationTables: List[TransformationTable] = List.empty[TransformationTable]
  
  
  def addFilter(filter: Filter): Unit = {
    
  }
  
  def addImage(image : Image): Unit = {
    
  }
  
  def addTransformationTable(table: TransformationTable): Unit = {
    
  }
  
  
}
