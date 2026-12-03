// שאמס אלזידנה - 214840316
// ספיר שיפרין - 325676112

package XO;

public class SelfGame extends Game {

    // בנאי
    public SelfGame() {
        super();
    }

    // ניהול משחק אוטומטי
    public void startGame(Player playerX, Player playerO)
            throws InterruptedException {

        printBoard();

        // הפעלת התהליכונים
        playerX.start();
        playerO.start();

        // המתנה לסיום התהליכונים
        playerX.join();
        playerO.join();
    }
}