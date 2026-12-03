package Race;

public class Track {
	private int finishedRacers = 1;
	
	public synchronized int finishRace() {
		this.finishedRacers++;
		return this.finishedRacers;
	}
}
