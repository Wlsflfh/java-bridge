package bridge.view;

import bridge.domain.MovingDirection;
import camp.nextstep.edu.missionutils.Console;

import java.util.Scanner;
import java.util.regex.Pattern;

public class InputView {

    private static final Scanner scanner = new Scanner(System.in);
    private static final String BRIDGE_SIZE_REGEX = "\\d+";

    private static final int MIN_BRIDGE_SIZE = 3;
    private static final int MAX_BRIDGE_SIZE = 20;

    public int readBridgeSizeUntilValid() {
        try {
            return readBridgeSize();
        } catch (IllegalArgumentException e) {
            OutputView.showErrorMessage(e.getMessage());
            return readBridgeSizeUntilValid();
        }
    }

    /**
     * 사용자가 이동할 칸을 입력받는다.
     */
    public MovingDirection readMovingUntilValid() {
        try {
            return MovingDirection.fromCommand(readMoving());
        } catch (IllegalArgumentException e) {
            OutputView.showErrorMessage(e.getMessage());
            return readMovingUntilValid();
        }
    }

    /**
     * 사용자가 게임을 다시 시도할지 종료할지 여부를 입력받는다.
     */
    public GameCommandOption readGameCommandUntilValid() {
        try {
            return GameCommandOption.fromCommand(readGameCommand());
        } catch (IllegalArgumentException e) {
            OutputView.showErrorMessage(e.getMessage());
            return readGameCommandUntilValid();
        }
    }

    private int readBridgeSize() {
        System.out.println("다리 건너기 게임을 시작합니다.\n" +
                "\n다리의 길이를 입력해주세요.");
        return validateBridgeSize(parseUserInput(userInput()));
    }

    private int parseUserInput(String userInput) {
        if (!Pattern.matches(BRIDGE_SIZE_REGEX, userInput)) {
            throw new IllegalArgumentException("[ERROR] 잘못된 입력입니다. 다시 입력해주세요.");
        }

        return Integer.parseInt(userInput);
    }

    private int validateBridgeSize(int bridgeSize) {
        if (bridgeSize < MIN_BRIDGE_SIZE || bridgeSize > MAX_BRIDGE_SIZE) {
            throw new IllegalArgumentException("[ERROR] 다리 길이는 3부터 20 사이의 숫자여야 합니다.");
        }

        return bridgeSize;
    }

    private String readMoving() {
        System.out.println("\n이동할 칸을 선택해주세요. (위: U, 아래: D)");
        return userInput();
    }

    private String readGameCommand() {
        System.out.println("\n게임을 다시 시도할지 여부를 입력해주세요. (재시도: R, 종료: Q)");
        return userInput();
    }

    private String userInput() {
        return scanner.nextLine();
//        return Console.readLine();
    }
}