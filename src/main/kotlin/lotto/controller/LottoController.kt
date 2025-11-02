package lotto.controller

import lotto.Lotto
import lotto.model.LottoGenerator
import lotto.view.InputView
import lotto.view.OutputView

class LottoController {
    fun run() {
        val count = getPriceInput()
        val lottos = purchaseLottos(count)
        OutputView.printPurchasedLottos(lottos)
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

    fun purchaseLottos(count: Int): List<Lotto> {
        return List(count) { LottoGenerator.generate() }
    }

    fun getWinningNumber() {
        OutputView.printWinningNumberInputMessage()
        while (true) {
            try {
                val winningNumber = InputView.readWinningNumberInput()
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}