package modules.conversion

import modules.conversion.tables.LinearTable

final class PaulBourkeTable extends LinearTable {

  override val scale: Vector[Char] =
    "$@B%8&WM#*oahkbdpqwmZO0QLCJUYXzcvunxrjft/\\|()1{}[]?-_+~<>i!lI;:,\"^`'. ".toVector
}
