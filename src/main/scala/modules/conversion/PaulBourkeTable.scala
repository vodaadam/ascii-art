package modules.conversion

/**
 * Paul Bourke ASCII scale table.
 *
 * @param scale character scale
 */
final class PaulBourkeTable(
                             override val scale: Vector[Char] = Vector(
                               '$', '@', 'B', '%', '8', '&', 'W', 'M', '#', '*',
                               'o', 'a', 'h', 'k', 'b', 'd', 'p', 'q', 'w', 'm',
                               'Z', 'O', '0', 'Q', 'L', 'C', 'J', 'U', 'Y', 'X',
                               'z', 'c', 'v', 'u', 'n', 'x', 'r', 'j', 'f', 't',
                               '/', '\\', '|', '(', ')', '1', '{', '}', '[', ']',
                               '?', '-', '_', '+', '~', '<', '>', 'i', '!', 'l',
                               'I', ';', ':', ',', '"', '^', '`', '\'', '.'
                             )
                           ) extends LinearTable(scale)
