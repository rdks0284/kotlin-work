// Task 7.7.1: statistics functions

fun median(stList: List<Float>): Float {
    val statList = stList.sorted()
    val listSize = stList.size

    val mid = listSize / 2

    var median = 0.0f

    if (listSize % 2 == 0) {
        median = 0.5f * (statList[mid] + statList[mid - 1])
    } else {
        median = statList[mid]
    }

    return median
}

fun display(stList: List<Float>) {
    println("Minimum: ${stList.min()}")
    println("Maximum: ${stList.max()}")
    println("Mean: ${stList.average()}")
    println("Median: ${median(stList)}")
}