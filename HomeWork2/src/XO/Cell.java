//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112

package XO;

public class Cell {

    // מספר השורה של התא
    private final int row;

    // מספר העמודה של התא
    private final int col;

    // בנאי המקבל את מיקום התא בלוח
    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }

    // החזרת מספר השורה
    public int getRow() {
        return row;
    }

    // החזרת מספר העמודה
    public int getCol() {
        return col;
    }
}
