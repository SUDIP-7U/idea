fun main() {
    val brain = HumanBrain()
    brain.learnedHELPLESSNESS()

    amgdala.activate()

    val heartBeat = HeartBeat()
    heartBeat.learnedHELPLESSNESS()
    println("HeartBeat triggered: ${heartBeat.Triggered()}")
    println("feeling tired : ${heartBeat.tired()}")

    val thought = thoughts()
    thought.learnedHELPLESSNESS()
    println("Thoughts triggered: ${thought.Triggered()}")
    println("Thoughts tired: ${thought.tired()}")

    val solution = Solution()
    solution.learnedHELPLESSNESS()
    println("Solution triggered: ${solution.Triggered()}")
    println("Solution tired: ${solution.tired()}")
}

abstract class FalsePermance() {
    abstract fun learnedHELPLESSNESS()
    abstract fun Triggered() : Boolean
    abstract fun tired() : Boolean
}

class HumanBrain : FalsePermance() {
    override fun learnedHELPLESSNESS() {
        println("Brain is a Human brain")
    }

    override fun Triggered(): Boolean {
        return false
    }

    override fun tired(): Boolean {
        return false
    }
}

object amgdala {
    fun activate() {
        println("Amygdala activated - fear response triggered")
    }
    fun deactivate() {
        println("Amygdala deactivated - calm state restored")
    }
}

class HeartBeat : FalsePermance() {
    override fun learnedHELPLESSNESS() {
        println("Brain triggered and pumping HeartBeat very badly")
    }
    override fun Triggered(): Boolean {
        return true
    }
    override fun tired(): Boolean {
        println("I am feeling very badly tired")
        return true
    }
}

class thoughts : FalsePermance() {
    override fun learnedHELPLESSNESS() {
        println("Negative thoughts are the root caasue of trigger !!")
    }
    override fun Triggered(): Boolean {
        return true
    }
    override fun tired(): Boolean {
        return true
    }
}

open class FilteredThoughts : FalsePermance() {
    override fun learnedHELPLESSNESS() {
        println("Filtering negative thoughts...")
    }
    override fun Triggered(): Boolean {
        return false
    }
    override fun tired(): Boolean {
        return false
    }
}

class Solution : FilteredThoughts() {
    override fun learnedHELPLESSNESS() {
        println("Solution triggered and Positive thoughts and Reality ")
    }
}