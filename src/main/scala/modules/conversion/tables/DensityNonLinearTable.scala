package modules.conversion.tables

final class DensityNonLinearTable extends NonlinearTable {
  override def buckets: Vector[Bucket] = Vector(
    Bucket(0, 10, '@'),
    Bucket(11, 25, '#'),
    Bucket(26, 45, '%'),
    Bucket(46, 70, 'M'),
    Bucket(71, 100, 'X'),
    Bucket(101, 130, 'O'),
    Bucket(131, 160, '+'),
    Bucket(161, 190, '='),
    Bucket(191, 220, '-'),
    Bucket(221, 240, '.'),
    Bucket(241, 255, ' ')
  )
}
