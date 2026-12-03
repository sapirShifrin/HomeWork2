//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112
// Student 1: Name, ID
// Student 2: Name, ID

package stocks;

import stocks.StockServer.Stock;

public class Main {

    public static void main(String[] args) {

        // יצירת שרת מניות משותף
        StockServer server = new StockServer();

        // יצירת שלושת התהליכונים שקוראים מניות
        StockReaderThread trader1 =
                new StockReaderThread(
                        "Tami Tan", server, Stock.MICROSOFT);

        StockReaderThread trader2 =
                new StockReaderThread(
                        "Tim Saroli", server, Stock.APPLE);

        StockReaderThread trader3 =
                new StockReaderThread(
                        "Sima Didas", server, Stock.GOOGLE);

        // יצירת תהליכון לעדכון המניות
        StockUpdateThread updater =
                new StockUpdateThread(server);

        // הפעלת כל התהליכונים
        trader1.start();
        trader2.start();
        trader3.start();
        updater.start();
    }
}