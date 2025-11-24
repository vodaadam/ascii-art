package modules.ui_handler

class RawToken {
  private var list: List[String] = List.empty[String]
  def add(token: String): Unit = {
    list = list :+ token
  }
  def toList: List[String] = list
}
