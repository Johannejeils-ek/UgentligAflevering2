package com.example.lib

/* ----------- EXERCISE 1. ----------- */

class Employee(private var firstName: String, private var lastName: String, monthlySalary: Float){
    private var raise: Float = 0.10f

    private var monthlySalary: Float = monthlySalary
        set(value) {
            if (value >= 0) {
                field = value
            } else {
                println("Price cannot be negative. Keeping old price: $field")
            }
        }

    init {
        if (monthlySalary < 0) {
            println("Monthly Salary cannot be negative. Setting to 0.")
            this.monthlySalary = 0.0f
        }
    }

    fun applyRaise() {
        monthlySalary -= monthlySalary * raise / 100.0f
    }


    override fun toString(): String {
        return "Employee(First name = '$firstName', Last name = '$lastName' price = $monthlySalary)"
    }

}