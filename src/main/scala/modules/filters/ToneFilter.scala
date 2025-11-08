package modules.filters

trait ToneFilter {
  def apply(img: ImageGrey): ImageGrey
}
