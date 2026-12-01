public enum Money {
    ONE(1), FIVE(5), TEN(10), TWENTY(20), FIFTY(50), HUNDRED(100);

    private final int denomination;

    Money(int denomination) {
        this.denomination = denomination;
    }

    public int getDenomination() {
        return denomination;
    }

    // returns null if there is no such banknote
    public static Money find(int denomination) {
        for (Money money : values()) {
            if (money.denomination == denomination) {
                return money;
            }
        }
        return null;
    }
}
