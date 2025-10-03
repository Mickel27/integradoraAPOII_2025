package ui;

import model.*;

public class Main {

    private GameController gameController;

    public static void main(String[] args) {
        GameController gameController = new GameController();

        gameController.startGame();
    }

    public void showMenu() {
        // TODO - implement UIController.showMenu
        throw new UnsupportedOperationException();
    }

    public void showGame() {
        // TODO - implement UIController.showGame
        throw new UnsupportedOperationException();
    }
}