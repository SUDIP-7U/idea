
fun main() {
    val name = "Kotlin"
    var found = false
    val input = readLine()?.lowercase()

    for (i in name.indices) {

        println("i = $i")

       found = true

    }

    if (!found) {
        println(" Do Business !!")
    }

    if (found) {
        println("take a space from life")
    }

    if (name == "Kotlin") {
        println("Kotlin is just an word")

    }
}