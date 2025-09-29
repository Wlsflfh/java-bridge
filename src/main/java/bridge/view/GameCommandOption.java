package bridge.view;


public enum GameCommandOption {

    RETRY("R"),
    QUIT("Q");

    private final String command;

    GameCommandOption(String command) {
        this.command = command;
    }

    public static GameCommandOption fromCommand(String input) {
        if (RETRY.matches(input)) {
            return RETRY;
        }

        if (QUIT.matches(input)) {
            return QUIT;
        }

        throw new IllegalArgumentException("[ERROR] 잘못된 입력입니다. 다시 입력해 주세요.");
    }

    public boolean isRetry() {
        return this == RETRY;
    }

    public boolean isQuit() {
        return this == QUIT;
    }

    private boolean matches(String input) {
        return this.command.equalsIgnoreCase(input);
    }
}