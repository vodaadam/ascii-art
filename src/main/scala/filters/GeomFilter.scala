package filters
import image.*

trait GeomFilter {
  def applyAscii(img: ImageAscii): ImageAscii
}
