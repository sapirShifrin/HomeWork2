//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112

package stocks;

import java.util.Random;
import stocks.StockServer.Stock;

public class StockUpdateThread extends Thread {

    // שרת המניות המשותף
    private final StockServer server;

    // יצירת מספרים אקראיים
    private final Random random = new Random();

    // בנאי
    public StockUpdateThread(StockServer server) {
        this.server = server;
    }

    @Override
    public void run() {

        // ביצוע 10 סבבי עדכון
        for (int i = 0; i < 10; i++) {

            // מעבר על כל סוגי המניות
            for (Stock stock : Stock.values()) {

                // יצירת ערך אקראי בין 100 ל-500
                int value = 100 + random.nextInt(401);

                // עדכון ערך המניה בשרת
                server.UpdateStock(stock, value);
            }

            try {

                // השהיית התהליכון למשך שנייה
                Thread.sleep(1000);

            } catch (InterruptedException e) {

                // טיפול בהפרעה לתהליכון
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}