package modules.conversion

import sun.java2d.SurfaceData.convertTo

trait TransformationTable {
  def map(g: Grey): Char
}
