package bridge.domain;

import bridge.view.StepResult;

import java.util.ArrayList;
import java.util.List;

/**
 * 다리 건너기 게임을 관리하는 클래스
 */
public class BridgeGame {

    private final List<String> bridge;
    private List<StepResult> myBridge = new ArrayList<>();

    private int currentRound = 0;
    private int retryCount = 1;
    private boolean isContinueGame = true;

    public BridgeGame(List<String> bridge) {
        this.bridge = bridge;
        System.out.println(bridge);
    }
    /**
     * 사용자가 칸을 이동할 때 사용하는 메서드
     * <p>
     * 이동을 위해 필요한 메서드의 반환 타입(return type), 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public void move(boolean isCorrectMove) {
        currentRound++;

        if (isCorrectMove) {
            myBridge.add(StepResult.SUCCESS);
        }

        if (!isCorrectMove) {
            myBridge.add(StepResult.FAIL);
        }

        if (currentRound == bridge.size() && isCorrectMove) isContinueGame = false;
    }

    public boolean isCorrectMove(MovingDirection movingDirection) {
        return bridge.get(currentRound).equals(movingDirection.getCommand());
    }
    /**
     * 사용자가 게임을 다시 시도할 때 사용하는 메서드
     * <p>
     * 재시작을 위해 필요한 메서드의 반환 타입(return type), 인자(parameter)는 자유롭게 추가하거나 변경할 수 있다.
     */
    public void retry() {
        currentRound = 0;
        retryCount++;
        myBridge = new ArrayList<>();
    }

    public boolean isClear() {
        return !myBridge.contains(StepResult.FAIL);
    }

    public void quitGame() {
        isContinueGame = false;
    }

    public List<String> getBridge() {
        return bridge;
    }

    public List<StepResult> getMyBridge() {
        return myBridge;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public boolean isContinueGame() {
        return isContinueGame;
    }
}