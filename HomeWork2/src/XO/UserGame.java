// שאמס אלזידנה - 214840316
// ספיר שיפרין - 325676112

package XO;

import java.util.Scanner;

public class UserGame extends Game {

    // בנאי
    public UserGame(Scanner scanner) {
        super();
    }

    // ניהול משחק בין המשתמש למחשב
    public void startGame(Player playerX, Player playerO)
            throws InterruptedException {

        // הדפסת הלוח ההתחלתי
        printBoard();

        // הפעלת התהליכונים
        playerX.start();
        playerO.start();

        // המתנה לסיום התהליכונים
        playerX.join();
        playerO.join();
    }
}