package bridge.view;

public enum StepResult {

    EMPTY(" "),
    SUCCESS("O"),
    FAIL("X");

    private final String symbol;

    StepResult(String symbol) {
        this.symbol = symbol;
    }

    public boolean isEqual(StepResult stepResult) {
        return this == stepResult;
    }

    public String getSymbol() {
        return symbol;
    }
}