@main
def Main(args: String*): Unit =
  if args.isEmpty then
    println("No args.")
  else {
    args.zipWithIndex.foreach { case (arg, i) => println(s"arg[$i] = $arg") }
  }
  val rt = new RawToken
  rt.add("hello")
  rt.add("world")
  println(rt.toList) // List(hello, world)
