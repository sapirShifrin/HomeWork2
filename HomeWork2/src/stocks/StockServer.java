//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112

package stocks;

import java.security.InvalidParameterException;

public class StockServer {

    // ערכים התחלתיים של המניות
    private int microsoftValue = 220;
    private int appleValue = 110;
    private int googleValue = 1512;

    // סוגי המניות הקיימות בשרת
    public enum Stock {
        MICROSOFT,
        APPLE,
        GOOGLE
    }

    // קריאת ערך מניה בצורה מסונכרנת
    public synchronized int GetStock(Stock stock) {

        switch (stock) {
            case MICROSOFT:
                return microsoftValue;

            case APPLE:
                return appleValue;

            case GOOGLE:
                return googleValue;

            default:
                throw new InvalidParameterException(
                    "no such stock type");
        }
    }

    // עדכון ערך מניה בצורה מסונכרנת
    public synchronized void UpdateStock(Stock stock, int value) {

        switch (stock) {
            case MICROSOFT:
                microsoftValue = value;
                break;

            case APPLE:
                appleValue = value;
                break;

            case GOOGLE:
                googleValue = value;
                break;

            default:
                throw new InvalidParameterException(
                    "no such stock type");
        }
    }
}