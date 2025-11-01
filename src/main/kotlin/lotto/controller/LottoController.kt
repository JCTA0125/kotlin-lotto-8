package lotto.controller

import lotto.view.InputView
import lotto.view.OutputView

class LottoController {
    fun run() {
        val count = getPriceInput()
    }

    fun getPriceInput(): Int {
        OutputView.printPriceInputMessage()
        val price = InputView.readPriceInput()
        return price / 1000
    }
}