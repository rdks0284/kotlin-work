// Task 7.7.1: program to compute stats for a numeric dataset

import kotlin.system.exitProcess

fun main(args: Array<String>) {
    if (args.size != 1) {
        println("Error: file is needed")
        exitProcess(1)
    }

    val reData = readData(args[0])
    display(reData)
}