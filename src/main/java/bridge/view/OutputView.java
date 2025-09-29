package bridge.view;

import bridge.domain.MovingDirection;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 사용자에게 게임 진행 상황과 결과를 출력하는 역할을 한다.
 */
public class OutputView {

    private List<StepResult> upperBridge = new ArrayList<>();
    private List<StepResult> lowerBridge = new ArrayList<>();

    /**
     * 현재까지 이동한 다리의 상태를 정해진 형식에 맞춰 출력한다.
     * <p>
     * 출력을 위해 필요한 메서드의 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public void printMap(List<String> bridge, List<StepResult> myBridge) {
        upperBridge = new ArrayList<>();
        lowerBridge = new ArrayList<>();

        for (int i = 0; i < myBridge.size(); i++) {
            if (myBridge.get(i).isEqual(StepResult.SUCCESS)) {
                if (MovingDirection.isUp(bridge.get(i))) {
                    upperBridge.add(myBridge.get(i));
                    lowerBridge.add(StepResult.EMPTY);
                }
                if (MovingDirection.isDown(bridge.get(i))) {
                    upperBridge.add(StepResult.EMPTY);
                    lowerBridge.add(myBridge.get(i));
                }
            } else {
                if (MovingDirection.isUp(bridge.get(i))) {
                    upperBridge.add(StepResult.EMPTY);
                    lowerBridge.add(myBridge.get(i));
                }
                if (MovingDirection.isDown(bridge.get(i))) {
                    upperBridge.add(myBridge.get(i));
                    lowerBridge.add(StepResult.EMPTY);
                }
            }
        }

        String upper = upperBridge.stream()
                .map(StepResult::getSymbol)
                .collect(Collectors.joining(" | "));
        String lower = lowerBridge.stream()
                .map(StepResult::getSymbol)
                .collect(Collectors.joining(" | "));

        System.out.println("[ " + upper + " ]");
        System.out.println("[ " + lower + " ]");
    }

    /**
     * 게임의 최종 결과를 정해진 형식에 맞춰 출력한다.
     * <p>
     * 출력을 위해 필요한 메서드의 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public void printGameResult(boolean isClear, int turn) {
        System.out.println("\n최종 게임 결과");

        String upper = upperBridge.stream()
                .map(StepResult::getSymbol)
                .collect(Collectors.joining(" | "));
        String lower = lowerBridge.stream()
                .map(StepResult::getSymbol)
                .collect(Collectors.joining(" | "));

        System.out.println("[ " + upper + " ]");
        System.out.println("[ " + lower + " ]");

        System.out.print("\n게임 성공 여부: ");
        if (isClear) System.out.println("성공");
        if (!isClear) System.out.println("실패");

        System.out.printf("총 시도한 횟수: %d", turn);
    }

    public static void showErrorMessage(String errorMessage) {
        System.out.println(errorMessage);
    }
}