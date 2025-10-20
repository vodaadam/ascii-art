package ascii_art.filters
import ascii_art.image.ImageChar
trait GeomFilter {
  def applyAscii(img: ImageChar): ImageChar
}
