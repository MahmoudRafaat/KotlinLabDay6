    import kotlinx.coroutines.*

    fun main() {
        runBlocking {

            val job1 = launch {
                try {
                    repeat(10) {
                        delay(1000)
                        println("Mahmoud $it")
                    }
                } catch (e: CancellationException) {
                    println("Job1 cancelled")
                }
            }

            job1.join()


            val job2 = launch {
                try {
                    repeat(10) {
                        delay(1000)
                        println("Mahmoud $it * 5")
                    }
                } catch (e: CancellationException) {
                    println("Job2 cancelled")
                    withContext(NonCancellable) {
                       delay(2000)
                   }
                }
            }
            delay(2000)
            println("Hello After finish")
            job2.cancelAndJoin()
            println("Canceled")
        }

    }