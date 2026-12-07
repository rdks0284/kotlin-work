// COMP2850 Portfolio: Week 2
// Functions for working with triangle geometry

import kotlin.math.sqrt

typealias Triangle = Triple<Double,Double,Double>

// Add isValidTriangle() and triangleArea() functions here
fun isValidTriangle(sides: Triangle): Boolean {

    val a = sides.first
    val b = sides.second
    val c = sides.third

    var isTriangle = true

    if (a >= b + c) {
        isTriangle = false
    }

    if (b >= a + c) {
        isTriangle = false
    }

    if (c >= a + b) {
        isTriangle = false
    }

    return isTriangle
}

fun triangleArea(sides: Triangle): Double {

    require(isValidTriangle(sides)) {"Not a valid triangle"}
    
    val a = sides.first
    val b = sides.second
    val c = sides.third

    val s = 0.5 * (a + b + c)

    val area = sqrt(s * (s - a) * (s - b) * (s - c))

    return area
}