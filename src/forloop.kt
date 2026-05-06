
abstract class DeeplinkedPerson {
    abstract val chorName: String
}

class Hacker : DeeplinkedPerson() {
    override val chorName: String = "Real life Data Hacker"
}

object CousinHacker : DeeplinkedPerson() {
    override val chorName: String = "Dipta"
}
class EmotionalHacker : DeeplinkedPerson() {
    override val chorName: String = "Chameli Banik"
}

fun main(){
    val hacker = Hacker()
    val hacker3 = EmotionalHacker()
    println(hacker.chorName)
    println(CousinHacker.chorName)
    println(hacker3.chorName)
}