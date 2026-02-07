package com.example.lib



fun main(){
    exercise1()

    exercise2()

    exercise3()

}

// Exercise 1.
fun exercise1(){
    val employee1 = Employee("Lars","Larsen", 34825.4f)
    val employee2 = Employee("Simon","Kvist", 13578.92f)

    println(employee1)
    println(employee2)

    employee1.applyRaise()
    employee2.applyRaise()
    println("\n")

    println("After Raise:")
    println(employee1)
    println(employee2)
    println("\n")
}

// Exercise 2.
fun exercise2(){
    val computer1 = Computer("Apple", 26456f)
    println(computer1)
    println("The new price is ${computer1.getDiscount()}")
    computer1.connectToInternet()

    val laptop1 = Laptop("Samsung", 9300f, 8)
    val smartPhone1 = SmartPhone("Google Pixel", 4750f)

    laptop1.upgrade8RAM()
    smartPhone1.unlockPhone()
    println("\n")
}

// Exercise 3.
fun exercise3(){
    val book: Product = Book("Book", 45f, 13)
    val shoe: Product = Shoe("Shoe", 530f, 3)
    val tShirt: Product = Tshirt("T-Shirt", 250f, 8)

    book.identifyProductCategory()
    println("\n")
    tShirt.identifyProductCategory()
    println("\n")
    shoe.identifyProductCategory()

}

//Exercise 4
/*
Den største forskel mellem senior‑koden og junior‑koden ligger i brugen af sealed class kontra abstract class.
En sealed class begrænser arven, så alle subklasser skal defineres i samme fil. Det giver en klar kontrol over,
hvilke typer der overhovedet kan eksistere i hierarkiet. Abstract class tillader derimod, at subklasser ligger
i forskellige filer, hvilket gør strukturen mere fleksibel, men også mindre sikker og mindre overskuelig i større projekter.

Senior‑koden bruger også expression bodies (=) i stedet for traditionelle blokke med {}, hvilket gør metoderne kortere
og mere direkte. Derudover anvendes kotlin.math.PI i stedet for Math.PI, hvilket gør koden mere idiomatisk
og mindre afhængig af Java‑biblioteket. Det giver et mere naturligt Kotlin‑udtryk.

Der er også en tydelig forskel i navngivningen af attributter, især i Triangle-klassen.
Senior‑koden bruger base, hvor junior‑koden bruger sideA. Base giver en langt bedre forståelse af, hvilken
side der bruges sammen med højden i arealberegningen. SideA er mere uklart og siger ikke rigtig noget om
formålet.

Generelt er senior‑kodens navne mere intuitive og geometrisk meningsfulde, hvilket gør det lettere at
arbejde med dem.

Overordnet set er senior‑koden både kortere, mere læsbar og mere forklarende i forhold til,
hvad de forskellige klasser og metoder skal bruges til. Junior‑koden er længere, har mere overflødig
 kode og fremstår mindre struktureret.

Jeg foretrækker derfor senior‑koden, fordi:
• sealed class giver en mere sikker og kontrolleret struktur
• koden er lettere at læse og forstå
• navngivningen er bedre og mere meningsfuld
 */


