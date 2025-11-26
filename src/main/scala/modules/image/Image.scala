package modules.image


trait Image {
  def width: Int

  def height: Int

  def get(x: Int, y: Int): Any

  def coords: Iterator[(Int, Int)]
}
