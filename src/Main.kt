data class Run(val id: Int, val day: String, val km: Int)

class RunRepository {
    private val runs = mutableListOf<Run>()
    fun saveRun(newRun: Run): Run {
        runs += newRun
        return newRun
    }

    fun findAll(): List<Run> {
        return runs
    }
}

fun main() {
    val runRepository = RunRepository()
    runRepository.saveRun(Run(1, "Monday", 5))
    runRepository.saveRun(Run(2, "Thursday", 10))

    println(runRepository.findAll())
}
