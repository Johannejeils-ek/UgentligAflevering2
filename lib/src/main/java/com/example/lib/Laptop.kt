package com.example.lib

/* ----------- EXERCISE 2. ----------- */

class Laptop(brand: String, price: Float, private var ram: Int): Computer(brand, price) {
    fun upgrade8RAM(){
        ram += 8
        battery -= 15

        println("$brand laptop is upgraded with 8GB")
    }

    fun upgrade16RAM(){
        ram += 16
        battery -= 15

        println("$brand laptop is upgraded with 16GB")
    }

    override fun toString(): String {
        return "Laptop(brand='$brand', ram=$ram, battery=$battery)"
    }
}