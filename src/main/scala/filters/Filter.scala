package filters
import image.*

trait Filter {
  def apply(image: Image): Image

}
