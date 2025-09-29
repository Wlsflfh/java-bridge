package bridge.controller;

import bridge.domain.*;
import bridge.view.GameCommandOption;
import bridge.view.InputView;
import bridge.view.OutputView;

public class BridgeGameController {

    private final InputView inputView;
    private final OutputView outputView;

    public BridgeGameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void playGame() {
        int bridgeSize = inputView.readBridgeSizeUntilValid();
        BridgeMaker bridgeMaker = new BridgeMaker(new BridgeRandomNumberGenerator());
        BridgeGame bridgeGame = new BridgeGame(bridgeMaker.makeBridge(bridgeSize));

        while (bridgeGame.isContinueGame()) {
            playRound(bridgeGame);
        }

        outputView.printGameResult(bridgeGame.isClear(), bridgeGame.getRetryCount());
    }

    public void playRound(BridgeGame bridgeGame) {
        boolean isCorrectMove = bridgeGame.isCorrectMove(inputView.readMovingUntilValid());
        bridgeGame.move(isCorrectMove);
        outputView.printMap(bridgeGame.getBridge(), bridgeGame.getMyBridge());

        if (!isCorrectMove) {
            GameCommandOption gameCommandOption = inputView.readGameCommandUntilValid();
            if (gameCommandOption.isRetry()) {
                bridgeGame.retry();
            }
            if (gameCommandOption.isQuit()){
                bridgeGame.quitGame();
            }
        }
    }
}