// שאמס אלזידנה - 214840316
// ספיר שיפרין - 325676112

package XO;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // הצגת אפשרויות המשחק
        System.out.println("Welcome to XO Game!");
        System.out.println("1. Computer VS Computer");
        System.out.println("2. User VS Computer");
        System.out.println("Choose game mode:");

        // קליטת בחירת המשתמש
        int choice;

        while (true) {

            if (!scanner.hasNext()) {
                scanner.close();
                return;
            }

            if (scanner.hasNextInt()) {

                choice = scanner.nextInt();
                scanner.nextLine();
                if (choice == 1 || choice == 2) {
                    break;
                }

            } else {
                scanner.next();
            }

            System.out.println(
                    "Invalid choice. Enter 1 or 2:");
        }

        Game game;
        Player playerX;
        Player playerO;

        // יצירת משחק ושחקנים בהתאם לבחירה
        if (choice == 1) {

            game = new SelfGame();

            playerX = new SelfPlayer(PlayerType.X, game);
            playerO = new SelfPlayer(PlayerType.O, game);

        } else {

            game = new UserGame(scanner);

            playerX = new UserPlayer(
                    PlayerType.X, game, scanner);

            playerO = new SelfPlayer(PlayerType.O, game);
        }

        try {

            // הפעלת גרסת המשחק המתאימה
            if (choice == 1) {

                ((SelfGame) game).startGame(playerX, playerO);

            } else {

                ((UserGame) game).startGame(playerX, playerO);
            }

            // הדפסת השחקן המנצח
            if (game.getWinner() != null) {

                System.out.println(
                        "Winner: " + game.getWinner());
            }

        } catch (InterruptedException e) {

            // עצירת המשחק במקרה של הפרעה
            game.cancelGame();
            Thread.currentThread().interrupt();

            System.out.println("Game interrupted.");
        }

        scanner.close();
    }
}
