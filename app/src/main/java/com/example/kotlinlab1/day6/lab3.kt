import kotlinx.coroutines.*

fun main() {
    runBlocking {

        val job1 = launch {
            try {
                repeat(10) {
                    println("Mahmoud $it")
                    delay(100)
                }
            } catch (e: CancellationException) {
                println("Job1 cancelled")
            }
        }

        val job2 = launch {
            try {
                repeat(10) {
                    println("Raafat $it")
                    delay(100)
                }
            } catch (e: CancellationException) {
                println("Job2 cancelled")
            }
        }

        delay(1000)


        job1.cancel()
        job2.cancel()

    }
}