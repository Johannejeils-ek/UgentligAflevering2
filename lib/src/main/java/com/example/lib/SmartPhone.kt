package com.example.lib

/* ----------- EXERCISE 2. ----------- */

class SmartPhone(brand: String, price: Float): Computer(brand, price){
    private var isLocked: Boolean = true

    fun unlockPhone(){
        isLocked = false
        println("$brand smartphone is unlocked")
    }

    fun lockPhone(){
        isLocked = true
        println("$brand smartphone is locked")
    }

    override fun toString(): String {
        return "SmartPhone(isLocked=$isLocked)"
    }
}