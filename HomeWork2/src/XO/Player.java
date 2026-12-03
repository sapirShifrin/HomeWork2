//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112

package XO;

public abstract class Player extends Thread {

    // סוג השחקן: איקס או עיגול
    protected final PlayerType type;

    // המשחק המשותף לשני השחקנים
    protected final Game game;

    // בנאי המקבל את סוג השחקן והמשחק
    public Player(PlayerType type, Game game) {
        this.type = type;
        this.game = game;
    }

    // החזרת סוג השחקן
    public PlayerType getType() {
        return type;
    }

    // החזרת המשחק
    public Game getGame() {
        return game;
    }

    // בדיקה האם הגיע תור השחקן
    public boolean isMyTurn() {
        return game.getTurn() == type;
    }

    // כל שחקן יממש את אופן המשחק שלו
    @Override
    public abstract void run();
}