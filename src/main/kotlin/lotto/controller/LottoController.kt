package lotto.controller

import lotto.Lotto
import lotto.model.LottoGenerator
import lotto.view.InputView
import lotto.view.OutputView

class LottoController {
    fun run() {
        val count = getPriceInput()
    }

    fun getPriceInput(): Int {
        OutputView.printPriceInputMessage()
        while (true) {
            try {
                val price = InputView.readPriceInput()
                return price / 1000
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}