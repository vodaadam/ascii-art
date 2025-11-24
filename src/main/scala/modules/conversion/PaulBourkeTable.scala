package modules.conversion

import modules.image.cell.Glyph

final class PaulBourkeTable(
                             override val scale: Vector[Glyph] =
                             Vector(
                               Glyph('$'),Glyph('@'), Glyph('B'), Glyph('%'), Glyph('8'), 
                               Glyph('&'), Glyph('W'), Glyph('M'), Glyph('#'), Glyph('*'),
                               Glyph('o'), Glyph('a'), Glyph('h'), Glyph('k'), Glyph('b'),
                               Glyph('d'), Glyph('p'), Glyph('q'), Glyph('w'), Glyph('m'),
                               Glyph('Z'), Glyph('O'), Glyph('0'), Glyph('Q'), Glyph('L'),
                               Glyph('C'), Glyph('J'), Glyph('U'), Glyph('Y'), Glyph('X'),
                               Glyph('z'), Glyph('c'), Glyph('v'), Glyph('u'), Glyph('n'),
                               Glyph('x'), Glyph('r'), Glyph('j'), Glyph('f'), Glyph('t'),
                               Glyph('/'), Glyph('\\'), Glyph('\\'), Glyph('|'), Glyph('('),
                               Glyph(')'), Glyph('1'), Glyph('{'), Glyph('}'), Glyph('['),
                               Glyph(']'), Glyph('?'), Glyph('-'), Glyph('_'), Glyph('+'),
                               Glyph('~'), Glyph('<'), Glyph('>'), Glyph('i'), Glyph('!'),
                               Glyph('l'), Glyph('I'), Glyph(';'), Glyph(':'), Glyph(','),
                               Glyph('"'), Glyph('^'), Glyph('`'), Glyph('\''), Glyph('.'), Glyph(' ')
                             )
                           ) extends LinearTable(scale)
