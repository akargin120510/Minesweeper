package grid;

import audio.SoundManager;
import ui.UIManager;

/**
 *
 * @author a.kargin
 */
public class GameLogic extends TileGrid {

    protected static boolean firstClick = true;
    protected static boolean disabled = false;

    public static void newGame(final int SIZE, final double DIFFICULTY) {
        newGrid(SIZE, DIFFICULTY);

        firstClick = true;
        disabled = false;

        updateCounter();
    }

    public static void lClick(int row, int column) {
        if (disabled) {
            return;
        }
        if (isFlag(row, column)) {
            return;
        }

        while (!isEmpty(row, column) && firstClick) {
            newGrid(size, difficulty);
        }

        if (isBomb(row, column)) {
            lost(row, column);
            SoundManager.play(SoundManager.BOMB);
            return;
        }
        if (state(row, column) == flagsAround(row, column) && !isHidden(row, column) && !isEmpty(row, column)) {
            numberClear(row, column);
            SoundManager.play(SoundManager.CLEAR);
        }
        if (!isEmpty(row, column)&& isHidden(row, column)){
            SoundManager.play(SoundManager.CLEAR);
        }

        firstClick = false;

        startTimer();
        clear(row, column);
        checkWin();
    }

    public static void rClick(int row, int column) {
        if (disabled) {
            return;
        }
        if (!isHidden(row, column)) {
            return;
        }
        if (isFlag(row, column)) {
            unflag(row, column);
            UIManager.setIcon(row, column, UIManager.HIDDEN);
            SoundManager.play(SoundManager.UNFLAG);
        } else {
            flag(row, column);
            UIManager.setIcon(row, column, UIManager.FLAG);
            SoundManager.play(SoundManager.FLAG);
        }

        startTimer();
        updateCounter();
    }

    private static void clear(int row, int column) {
        if (invalidLocation(row, column)) {
            return;
        }

        if (!isHidden(row, column)) {
            return;
        }

        if (isFlag(row, column) && !firstClick) {
            return;
        }

        if (isEmpty(row, column)) {
            SoundManager.play(SoundManager.EMPTYCLEAR);
        }

        UIManager.setIcon(row, column, state(row, column));
        reveal(row, column);

        if (!isEmpty(row, column)) {
            return;
        }

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                clear(row + i, column + j);
            }
        }
    }

    private static void numberClear(int row, int column) {

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }
                if (isFlag(row + i, column + j)) {
                    continue;
                }
                if (isBomb(row + i, column + j)) {
                    lost(row + i, column + j);
                    continue;
                }

                clear(row + i, column + j);
            }
        }
    }

    private static int flagsAround(int row, int column) {
        int flagsAround = 0;

        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                if (isFlag(row + i, column + j)) {
                    flagsAround++;
                }
            }
        }
        return flagsAround;
    }

    private static void lost(int bombRow, int bombColumn) {
        disabled = true;

        UIManager.lost();

        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                if (isBomb(row, column)) {
                    UIManager.setIcon(row, column, UIManager.BOMB);
                    continue;
                }

                if (isFlag(row, column)) {
                    UIManager.setIcon(row, column, UIManager.BADFLAG);
                }
            }
        }

        UIManager.setIcon(bombRow, bombColumn, UIManager.BOMBPRESSED);
    }

    private static void won() {
        disabled = true;

        UIManager.won();
    }

    private static void checkWin() {
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                if (isHidden(row, column) && !isBomb(row, column)) {
                    return;
                }
            }
        }
        SoundManager.play(SoundManager.WIN);
        won();
    }

    private static void startTimer() {
        UIManager.startTimer();
    }

    private static void updateCounter() {
        UIManager.updateCounter(bombAmount - flagAmount);
    }
}
