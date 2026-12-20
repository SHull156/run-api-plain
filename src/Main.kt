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

class RunController (private val runService: RunService){
    fun handleRequest(path: String): String{
        return when(path){
            "/runs/long" -> "${runService.getLongRuns()}"
            "/runs/total" -> "Total: ${runService.totalKm()} km"
            else -> "404 Not Found"
        }
    }
}

fun main() {
    val runRepository = RunRepository()
    runRepository.saveRun(Run(1, "Monday", 5))
    runRepository.saveRun(Run(2, "Thursday", 10))


    val runService = RunService(runRepository)
    println(runService.getLongRuns())
    println(runService.totalKm())

    val runController = RunController(runService)
    println(runController.handleRequest("/runs/long"))
    println(runController.handleRequest("/runs/total"))
    println(runController.handleRequest("/banana"))

}
