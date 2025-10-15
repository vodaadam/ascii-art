package filters
import image.*

trait ToneFilter {
  def applyGrey(img: ImageGrey): ImageGrey
}
