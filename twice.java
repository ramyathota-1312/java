import java.util.*

fun main() {
    val scanner = Scanner(System.`in`)
    val t = scanner.nextInt()

    repeat(t) {
        val n = scanner.nextInt()
        val freq = IntArray(n + 1)

        repeat(n) {
            val value = scanner.nextInt()
            freq[value]++
        }

        var score = 0
        for (i in 1..n) {
            score += freq[i] / 2
        }

        println(score)
    }
}