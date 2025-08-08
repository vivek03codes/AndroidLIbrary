package com.example.mathlibrary

object Arithmetics {
    fun add(vararg numbers: Double): Double {
        return numbers.sum()
    }

    fun subtract(vararg numbers: Double): Double {
        if (numbers.isEmpty()) return 0.0
        var result = numbers[0]
        for (i in 1 until numbers.size) {
            result -= numbers[i]
        }
        return result
    }

    fun mulitply(vararg numbers: Double): Double {
        if (numbers.isEmpty()) return 0.0
        var result = numbers[0]
        for (i in 1 until numbers.size) {
            result *= numbers[i]
        }
        return result
    }
}