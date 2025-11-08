package ascii_art.transformation_table

trait LinearTable extends TransformationTable{
  /** Stupnice znaků v pořadí od nejtmavšího po nejsvětlejší */
  def scale: Vector[Char]

  /** Do kterého koše (indexu) spadne daná šedá? */
  def index(g: Grey): Int
}
