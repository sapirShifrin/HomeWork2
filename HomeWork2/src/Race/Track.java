//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112

package Race;

public class Track {

    // Number of racers who finished the race
    private int finishedRacers = 0;

    // Updates the counter and returns the racer's place
    public synchronized int finishRace() {
        this.finishedRacers++;
        return this.finishedRacers;
    }

}
