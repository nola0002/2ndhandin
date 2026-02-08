package com.example.lib


fun main(){

    val kevin: Employee = Employee("Kevin", "Hano", 30000.00)

    val simone: Employee = Employee("Simone", "Kristensen", 40000.00)

    kevin.givePercentRaise(10)
    println(kevin)
    simone.givePercentRaise(10)
    println(simone)
}