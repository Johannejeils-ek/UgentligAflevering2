package com.example.lib

/* ----------- EXERCISE 3. ----------- */

class Tshirt(name: String, price: Float, quantity: Int): Product(name, price, quantity) {

    override fun identifyProductCategory() {
        super.identifyProductCategory()
         println("I am a T-shirt")
    }


}

