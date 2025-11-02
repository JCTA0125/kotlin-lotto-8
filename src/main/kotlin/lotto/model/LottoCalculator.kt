package lotto.model

import lotto.Lotto

class LottoCalculator(
    private val purchasedLottos: List<Lotto>,
    private val winningNumbers: List<Int>,
    private val bonusNumber: Int
) {
    fun calculate(): Map<Rank, Int> {
        val result = mutableMapOf<Rank, Int>()
        for (lotto in purchasedLottos) {
            val rank = calculateRank(lotto)
            if (rank != Rank.ZERO) {
                result[rank] = (result[rank] ?: 0) + 1
            }
        }
        return result
    }

    fun calculateRank(lotto: Lotto): Rank {
        val matchCount = lotto.matchCount(winningNumbers)
        val hasBonus = lotto.contains(bonusNumber)
        return Rank.of(matchCount, hasBonus)
    }
}