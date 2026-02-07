package com.example.lib



import kotlin.math.PI


sealed class Shape(
    val color: String,
    val isTransparent: Boolean
) {
    abstract fun calculatePerimeter(): Double
    abstract fun calculateArea(): Double
}


class Circle(
    private val radius: Double,
    color: String,
    isTransparent: Boolean
) : Shape(color, isTransparent) {

    override fun calculatePerimeter(): Double =
        2 * PI * radius

    override fun calculateArea(): Double =
        PI * radius * radius
}


class Triangle(
    private val base: Double,
    private val height: Double,
    private val sideB: Double,
    private val sideC: Double,
    color: String,
    isTransparent: Boolean
) : Shape(color, isTransparent) {

    override fun calculatePerimeter(): Double =
        base + sideB + sideC

    override fun calculateArea(): Double =
        (base * height) / 2
}
