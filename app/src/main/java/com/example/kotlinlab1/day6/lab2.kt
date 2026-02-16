import kotlinx.coroutines.*
suspend fun factorial(n: Int): Int {
    return when {
        n > 1 ->{
            delay(100)
            n * factorial(n - 1)
        }
        else -> 1
    }
}

fun main() {
    runBlocking {
        val fact = async {
            factorial(3)
        }
       println(fact.await())
        }
    }

