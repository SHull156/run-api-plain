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

class RunService (private val runRepository: RunRepository){
    fun getLongRuns(): List<Run>{
        return runRepository.findAll().filter{it.km >= 10}
    }
    fun totalKm(): Int{
        return runRepository.findAll().sumOf{it.km}
    }
}

fun main() {
    val runRepository = RunRepository()
    runRepository.saveRun(Run(1, "Monday", 5))
    runRepository.saveRun(Run(2, "Thursday", 10))


    val runService = RunService(runRepository)
    println(runService.getLongRuns())
    println(runService.totalKm())
}
