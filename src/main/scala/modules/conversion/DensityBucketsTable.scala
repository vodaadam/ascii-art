package modules.conversion

/**
 * Default density buckets ASCII table.
 *
 * @param transformationSpec predefined buckets
 */
final class DensityBucketsTable(
                                 transformationSpec: Vector[Bucket] = Vector(
                                   Bucket(0, 10, '@'),
                                   Bucket(10, 25, '#'),
                                   Bucket(25, 45, '%'),
                                   Bucket(45, 70, 'M'),
                                   Bucket(70, 100, 'X'),
                                   Bucket(100, 130, 'O'),
                                   Bucket(130, 160, '+'),
                                   Bucket(160, 190, '='),
                                   Bucket(190, 220, '-'),
                                   Bucket(220, 240, '.'),
                                   Bucket(240, 255, ' ')
                                 )
                               ) extends BucketsTable(transformationSpec)
