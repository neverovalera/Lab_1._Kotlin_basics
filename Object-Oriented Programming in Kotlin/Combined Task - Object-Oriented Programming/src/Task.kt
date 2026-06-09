// TODO: Оголосіть клас Worker(val name: String, val hourlyRate: Int)
// Додайте init { ... }
// Додайте var hoursWorked та val salary
class Worker(val name: String, val hourlyRate: Int) {
    var hoursWorked: Int = 0
        set(value) {
            if (value >= 0) {
                field = value
            }
            // якщо value < 0 — нічого не робимо
        }

    val salary: Int
        get() = hourlyRate * hoursWorked

    init {
        if (hourlyRate <= 0) {
            throw IllegalArgumentException("Hourly rate must be greater than 0")
        }
    }
}