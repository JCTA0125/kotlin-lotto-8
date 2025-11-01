package lotto.view

import camp.nextstep.edu.missionutils.Console
import lotto.util.InputValidator

object InputView {
    fun readPriceInput(): Int {
        val price = Console.readLine()
        return InputValidator.validatePriceInput(price)
    }
}