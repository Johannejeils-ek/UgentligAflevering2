package com.example.lib

/* ----------- EXERCISE 3. ----------- */

// name, price, and quantity
open class Product(protected val name: String, protected val price: Float, protected val quantity: Int) {

    open fun identifyProductCategory(){
        println("Product Identification:")
    }

    override fun toString(): String {
        return "Product(name='$name', price=$price, quantity=$quantity)"
    }
}

