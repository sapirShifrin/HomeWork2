// שאמס אלזידנה - 214840316
// ספיר שיפרין - 325676112

package XO;

import java.util.List;
import java.util.Random;

public class SelfPlayer extends Player {

    // יצירת מספרים אקראיים
    private final Random random = new Random();

    // בנאי
    public SelfPlayer(PlayerType type, Game game) {
        super(type, game);
    }

    @Override
    public void run() {

        while (!game.isGameOver()) {

            try {
                // המתנה של 500 מילישניות
                Thread.sleep(500);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            // בדיקה האם המשחק הסתיים
            if (game.isGameOver()) {
                return;
            }

            // בדיקה האם הגיע תור השחקן
            if (!isMyTurn()) {
                continue;
            }

            // קבלת התאים הפנויים
            List<Cell> freeCells = game.getFreeCells();

            if (freeCells.isEmpty()) {
                return;
            }

            // בחירת תא אקראי
            int index = random.nextInt(freeCells.size());
            Cell cell = freeCells.get(index);

            // ביצוע המהלך
            game.makeMove(
                    type,
                    cell.getRow(),
                    cell.getCol()
            );
        }
    }
}