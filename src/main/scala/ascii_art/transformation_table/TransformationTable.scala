package ascii_art.transformation_table

import sun.java2d.SurfaceData.convertTo

trait TransformationTable {
  def map(g: Grey): Char
}
