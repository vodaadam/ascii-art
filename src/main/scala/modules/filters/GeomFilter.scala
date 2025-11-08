package modules.filters

trait GeomFilter extends Filter{
  def apply(img: ImageChar): ImageChar
}
