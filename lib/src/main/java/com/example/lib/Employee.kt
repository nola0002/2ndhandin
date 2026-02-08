package com.example.lib

class Employee(val firstName: String,
               val lastName: String,
               monthlySalary: Double
) {
    var monthlySalary: Double = monthlySalary // https://www.youtube.com/watch?v=rlJHzsgUwos
        set(value) {
            if (value >= 0) {
                field = value
            } else {
                field = 0.0
            }
        }



    fun givePercentRaise (percent: Int) {
        val calculateRaise = (monthlySalary * percent) / 100
        monthlySalary += calculateRaise
    }

    override fun toString(): String {
        return "Employee(firstName='$firstName', lastName='$lastName', monthlySalary=$monthlySalary)"
    }


}



