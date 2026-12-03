// שאמס אלזידנה - 214840316
// ספיר שיפרין - 325676112

package XO;

import java.util.Scanner;

public class UserPlayer extends Player {

    // קליטת נתונים מהמשתמש
    private final Scanner scanner;

    // בנאי
    public UserPlayer(PlayerType type, Game game,
                      Scanner scanner) {
        super(type, game);
        this.scanner = scanner;
    }

    @Override
    public void run() {

        while (!game.isGameOver()) {

            try {

                // המתנה עד שמגיע תור השחקן
                synchronized (game) {

                    while (!game.isGameOver()
                            && !isMyTurn()) {
                        game.wait();
                    }

                    if (game.isGameOver()) {
                        return;
                    }
                }

            } catch (InterruptedException e) {
                game.cancelGame();
                Thread.currentThread().interrupt();
                return;
            }

            // בקשת קואורדינטות
            System.out.println("Player " + type
                    + ", enter row and column (0-4):");

            // בדיקה האם הקלט הסתיים
            if (!scanner.hasNextLine()) {
                game.cancelGame();
                return;
            }

            // קריאת שורה שלמה
            String input = scanner.nextLine().trim();

            // הפרדת הקלט לשני מספרים
            String[] parts = input.split("\\s+");

            if (parts.length != 2) {
                System.out.println("Invalid input.");
                continue;
            }

            try {

                int row = Integer.parseInt(parts[0]);
                int col = Integer.parseInt(parts[1]);

                // ביצוע המהלך
                boolean success =
                        game.makeMove(type, row, col);

                // בדיקת חוקיות המהלך
                if (!success && !game.isGameOver()) {
                    System.out.println(
                            "Invalid move. Try again.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Invalid input.");
            }
        }
    }
}