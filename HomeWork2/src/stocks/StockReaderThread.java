//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112

package stocks;

import java.util.Random;
import stocks.StockServer.Stock;

public class StockReaderThread extends Thread {

    // שם הסוחר
    private final String traderName;

    // שרת המניות המשותף
    private final StockServer server;

    // סוג המניה שהסוחר קורא
    private final Stock stock;

    // יצירת מספרים אקראיים
    private final Random random = new Random();

    // בנאי
    public StockReaderThread(String traderName,
                             StockServer server,
                             Stock stock) {

        this.traderName = traderName;
        this.server = server;
        this.stock = stock;
    }

    @Override
    public void run() {

        // ביצוע 10 קריאות של ערך המניה
        for (int i = 0; i < 10; i++) {

            // קריאת ערך המניה מהשרת
            int value = server.GetStock(stock);

            // הדפסת נתוני המניה
            System.out.println("Name: " + traderName
                    + ", " + getStockName()
                    + " Stock: " + value + " USD");

            try {

                // שינה אקראית בין שנייה ל-3 שניות
                Thread.sleep(1000 + random.nextInt(2001));

            } catch (InterruptedException e) {

                // טיפול בהפרעה לתהליכון
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    // החזרת שם המניה לצורך ההדפסה
    private String getStockName() {

        switch (stock) {
            case MICROSOFT:
                return "Microsoft";

            case APPLE:
                return "Apple";

            case GOOGLE:
                return "Google";

            default:
                return stock.name();
        }
    }
}