package com.example.lib

/* ----------- EXERCISE 2. ----------- */


open class Computer(protected val brand: String, protected val price: Float){
    protected var battery: Int = 100

    fun getDiscount(): String {
        val discount: Float = price * 0.20f
        val newPrice: Float = price - discount
        return "The new price of the $brand computer is $newPrice kr."
    }

    fun connectToInternet(){
        println("$brand computer connected to internet")
    }

    override fun toString(): String {
        return "Computer(brand='$brand', price=$price)"
    }
}


