package modules

trait Matcher[T, R] {
  def accept(t: T): Option[R]
}
