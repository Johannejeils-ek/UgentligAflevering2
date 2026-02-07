/* --------- Code (Junior Version) --------- */



abstract class Shape(val color: String, val isTransparent: Boolean) {
    abstract fun calculatePerimeter(): Double

    abstract fun calculateArea(): Double
}

class Circle(private val radius: Double, color: String, isTransparent: Boolean) : Shape(color, isTransparent) {

    override fun calculatePerimeter(): Double {
        return 2 * Math.PI * radius
    }

    override fun calculateArea(): Double {
        return Math.PI * radius * radius
    }
}

class Triangle(
    private val sideA: Double,
    private val sideB: Double,
    private val sideC: Double,
    private val height: Double,
    color: String,
    isTransparent: Boolean
) : Shape(color, isTransparent) {

    override fun calculatePerimeter(): Double {
        return sideA + sideB + sideC
    }

    override fun calculateArea(): Double {
        return (sideA * height) / 2
    }
}

