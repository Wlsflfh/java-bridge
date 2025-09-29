package bridge.domain;

public enum MovingDirection {

    UP("U"),
    DOWN("D");

    private final String command;

    MovingDirection(String command) {
        this.command = command;
    }

    public static MovingDirection fromCommand(String input) {
        if (isUp(input)) {
            return UP;
        }

        if (isDown(input)) {
            return DOWN;
        }

        throw new IllegalArgumentException("[ERROR] 잘못된 입력입니다. 다시 입력해 주세요.");
    }

    public static boolean isUp(String input) {
        return UP.matches(input);
    }

    public static boolean isDown(String input) {
        return DOWN.matches(input);
    }

    private boolean matches(String input) {
        return this.command.equalsIgnoreCase(input);
    }

    public String getCommand() {
        return command;
    }
}