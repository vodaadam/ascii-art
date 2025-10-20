package ascii_art.transformation_table

trait NonlinearTable extends TransformationTable{
  /** Seznam intervalů 0..255 s přiřazeným znakem (musí pokrýt celé rozmezí, bez překryvů) */
  def buckets: Vector[Bucket]

  /** Najde bucket pro danou šedou (index ve vektoru) */
  def findBucket(g: Grey): Int
}
