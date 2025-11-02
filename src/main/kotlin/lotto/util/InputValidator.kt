package lotto.util

object InputValidator {
    fun validatePriceInput(input: String): Int {
        require(input.all { it.isDigit() }) { "[ERROR] 숫자만 입력 가능합니다." }
        val price = input.toInt()
        require(price >= 1000) { "[ERROR] 최소 1000원 이상 입력해야 합니다." }
        require(price % 1000 == 0) { "[ERROR] 1000원 단위로 입력해야 합니다." }
        return price
    }

    fun validateWinningNumberInput(input: String): List<Int> {
        val numbers = input.split(",")
            .map { it.trim().toIntOrNull() ?: throw IllegalArgumentException("[ERROR] 숫자만 입력 가능합니다.") }
        require(numbers.size == 6) { "[ERROR] 당첨 번호는 6개여야 합니다." }
        return numbers
    }
}