//שאמס אלזידנה -214840316
//ספיר שיפרין -325676112
package Race;

public class Racer implements Runnable {

    // Racer fields
    private static int globalId = 1;
    private int id;
    private int speed;
    private Track track;

    // Initializes the racer fields
    public Racer(int speed, Track track) {

        // Checks if the speed is valid
        if (speed > 0 && speed <= 10)
            this.speed = speed;
        else
            throw new IllegalArgumentException("Invalid speed");

        this.track = track;

        // Gives each racer a unique ID
        synchronized (Racer.class) {
            this.id = globalId;
            globalId++;
        }
    }

    // Simulates the race
    public void go() {

        // Sets the thread priority
        Thread.currentThread().setPriority(this.speed);

        // Runs 100 meters
        for (int i = 1; i <= 100; i++) {
            System.out.println("Runner " + this.id + " ran " + i + " meters");
        }

        // Gets the racer's final place
        int place = this.track.finishRace();

        // Prints the final place
        switch (place) {
            case 1:
                System.out.println("Runner " + this.id + " finished " + place + "st");
                break;

            case 2:
                System.out.println("Runner " + this.id + " finished " + place + "nd");
                break;

            case 3:
                System.out.println("Runner " + this.id + " finished " + place + "rd");
                break;

            default:
                System.out.println("Runner " + this.id + " finished " + place + "th");
                break;
        }
    }

    // Starts the racer's task
    @Override
    public void run() {
        go();
    }
}