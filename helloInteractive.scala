import scala.io.StdIn.readLine

@main def helloInteractive() =
    println("What is your name?")
    val name = readLine()

    println("Hello, " + name + "!")
    