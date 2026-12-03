package uk.co.veryhappythings.common


// Greatest Common Divisor
// https://en.wikipedia.org/wiki/Euclidean_algorithm
fun gcd(a: Int, b: Int): Int {
    var a = a
    var b = b
    while (b > 0) {
        val temp = b
        b = a % b
        a = temp
    }
    return a
}