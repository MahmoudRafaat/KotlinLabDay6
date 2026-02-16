import kotlinx.coroutines.*
import kotlin.random.Random


suspend fun sumArray(arr: IntArray): Int {
    return  arr.sum()
}

fun main(){
    runBlocking {
        val sum= async {
            val arr = IntArray(9) { Random.nextInt(100) }
            sumArray(arr)
        }

        val result = sum.await()

        println("The sum $result")
    }


}