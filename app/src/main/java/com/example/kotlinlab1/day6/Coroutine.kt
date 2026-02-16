import kotlinx.coroutines.*

fun main() {
runBlocking {
    val list = async {
        val numbers = mutableListOf<Int>()
        for (i in 1..10) {
            numbers.add(i)
            delay(100)
            println("added $i")
        }
        numbers
    }
launch {
        val list = list.await()
        list.forEach {
            delay(100)
            println("printed $it")
        }
    }
}
}
