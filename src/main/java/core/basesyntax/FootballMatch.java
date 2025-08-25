package core.basesyntax;

public class FootballMatch {

    /**
     * <p>С помощью тернарного оператора написать функцию, которая будет считать исход матча.
     * Метод будет принимать 4 параметра и возвращать целое число.
     * 4 параметра метода - результат матча и то, какую ставку сделал пользователь.
     * Пример: 0,2,1,1. Что значит: команды сыграли в счёт 0:2, а пользователь ставил 1:1.
     * Задача:
     * если пользователь угадал 100% результат - возвращать 2
     * если угадал, что выиграла какая-либо команда
     * (пр. сыграли 1:2, а ставил 0:3 или сыграли 2:2, а ставил 3:3 - то пользователь у выиграше)
     * то возвращать 1
     * если не угадал ничего - возвращать 0.</p>
     */
    private enum MatchNumeralResult {
        LOST,
        WON,
        EXACT_SCORE,
    }

    private enum MatchWinnerIndex {
        TIE,
        FIRST,
        SECOND
    }

    private MatchWinnerIndex getWinnerIndex (int bet1, int bet2) {
        if (bet1 == bet2) return  MatchWinnerIndex.TIE;

        return bet1 > bet2
                ? MatchWinnerIndex.FIRST
                : MatchWinnerIndex.SECOND;
    }

    private boolean getIsUserWon (int result1, int result2, MatchWinnerIndex winnerIndex) {
        if (winnerIndex == MatchWinnerIndex.TIE) {
            return result1 == result2;
        }

        return winnerIndex == MatchWinnerIndex.FIRST
                ? result1 > result2
                : result2 > result1;
    }

    public int matchResult(int result1, int result2, int bet1, int bet2) {
        if (bet1 == result1 && bet2 == result2) {
            return MatchNumeralResult.EXACT_SCORE.ordinal();
        }

        MatchWinnerIndex winnerIndex = getWinnerIndex(bet1, bet2);

        return getIsUserWon(result1, result2, winnerIndex)
                ? MatchNumeralResult.WON.ordinal()
                : MatchNumeralResult.LOST.ordinal();
    }
}
