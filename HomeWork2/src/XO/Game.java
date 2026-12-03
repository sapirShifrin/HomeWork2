// שאמס אלזידנה - 214840316
// ספיר שיפרין - 325676112

package XO;

import java.util.ArrayList;
import java.util.List;

public abstract class Game {

    // גודל לוח המשחק
    public static final int SIZE = 5;

    // מספר הסימנים הדרושים לניצחון
    private static final int WIN_LENGTH = 4;

    // לוח המשחק
    private final PlayerType[][] gameBoard;

    // השחקן שתורו לשחק
    private PlayerType turn;

    // השחקן המנצח
    private PlayerType winner;

    // האם המשחק הסתיים
    private boolean gameOver;

    // בנאי
    public Game() {
        gameBoard = new PlayerType[SIZE][SIZE];
        turn = PlayerType.X;
        winner = null;
        gameOver = false;
    }

    // החזרת השחקן שתורו לשחק
    public synchronized PlayerType getTurn() {
        return turn;
    }

    // החזרת השחקן המנצח
    public synchronized PlayerType getWinner() {
        return winner;
    }

    // בדיקה האם המשחק הסתיים
    public synchronized boolean isGameOver() {
        return gameOver;
    }

    // החזרת כל התאים הפנויים בלוח
    public synchronized List<Cell> getFreeCells() {

        List<Cell> freeCells = new ArrayList<>();

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {

                if (gameBoard[row][col] == null) {
                    freeCells.add(new Cell(row, col));
                }
            }
        }

        return freeCells;
    }

    // הדפסת לוח המשחק
    public synchronized void printBoard() {

        System.out.println("    0 1 2 3 4");

        for (int row = 0; row < SIZE; row++) {

            System.out.print(row + " | ");

            for (int col = 0; col < SIZE; col++) {

                if (gameBoard[row][col] == null) {
                    System.out.print("- ");
                } else {
                    System.out.print(
                            gameBoard[row][col] + " ");
                }
            }

            System.out.println();
        }

        System.out.println();
    }

    // ביצוע מהלך בצורה מסונכרנת
    public synchronized boolean makeMove(
            PlayerType player, int row, int col) {

        // בדיקה שהמשחק פעיל וזהו תור השחקן
        if (gameOver || player == null || turn != player) {
            return false;
        }

        // בדיקת גבולות הלוח
        if (row < 0 || row >= SIZE ||
                col < 0 || col >= SIZE) {
            return false;
        }

        // בדיקה שהתא פנוי
        if (gameBoard[row][col] != null) {
            return false;
        }

        // הכנסת הסימן ללוח
        gameBoard[row][col] = player;

        // הדפסת הלוח לאחר המהלך
        printBoard();

        // בדיקה האם השחקן ניצח
        if (checkWin(player)) {

            winner = player;
            gameOver = true;
        }

        // בדיקה האם הלוח מלא
        else if (getFreeCells().isEmpty()) {

            gameOver = true;
            System.out.println("Board is full");
        }

        // העברת התור לשחקן השני
        else {

            turn = (turn == PlayerType.X)
                    ? PlayerType.O : PlayerType.X;
        }

        // הערת התהליכונים הממתינים
        notifyAll();

        return true;
    }

    // בדיקת ניצחון בכל הכיוונים
    private boolean checkWin(PlayerType player) {

        for (int row = 0; row < SIZE; row++) {

            for (int col = 0; col < SIZE; col++) {

                if (gameBoard[row][col] == player) {

                    // בדיקה אופקית
                    if (checkDirection(
                            player, row, col, 0, 1)) {
                        return true;
                    }

                    // בדיקה אנכית
                    if (checkDirection(
                            player, row, col, 1, 0)) {
                        return true;
                    }

                    // בדיקה אלכסונית ימינה
                    if (checkDirection(
                            player, row, col, 1, 1)) {
                        return true;
                    }

                    // בדיקה אלכסונית שמאלה
                    if (checkDirection(
                            player, row, col, 1, -1)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    // בדיקת ארבעה סימנים רצופים בכיוון מסוים
    private boolean checkDirection(
            PlayerType player, int row, int col,
            int rowDirection, int colDirection) {

        for (int i = 0; i < WIN_LENGTH; i++) {

            int newRow = row + i * rowDirection;
            int newCol = col + i * colDirection;

            // בדיקת גבולות הלוח
            if (newRow < 0 || newRow >= SIZE ||
                    newCol < 0 || newCol >= SIZE) {
                return false;
            }

            // בדיקה שהסימן שייך לאותו שחקן
            if (gameBoard[newRow][newCol] != player) {
                return false;
            }
        }

        return true;
    }

    // עצירת המשחק במקרה של סיום הקלט
    public synchronized void cancelGame() {

        gameOver = true;
        notifyAll();
    }
}