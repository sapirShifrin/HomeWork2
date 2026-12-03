package Race;

public class Racer implements Runnable {
	private static int globalId= 1;
	private int id;
	private int speed;
	private Track track;
	
	public Racer (int speed, Track track) {
		if (speed > 0 && speed <=10)
			this.speed= speed;
		else
			throw new IllegalArgumentException("Invalid speed");
		this.track= track;
		synchronized(Racer.class) {
			this.id= globalId;
			globalId++;
		}
	}
	
	public void go() {
		Thread.currentThread().setPriority(this.speed);
		for(int i=1; i<=100; i++) {
			System.out.println("Runner " + this.id + " ran " + i + " meters");
		}
		switch(this.track.finishRace()) {
			case 1:
				System.out.println("Runner " + this.id + " finished " + this.track.finishRace() + " st");
				break;
			case 2:
				System.out.println("Runner " + this.id + " finished "+ this.track.finishRace() + " nd");
				break;
			case 3:
				System.out.println("Runner " + this.id + " finished "+ this.track.finishRace() + " rd");
				break;
			default:
				System.out.println("Runner " + this.id + " finished " + this.track.finishRace() + " th");
				break;
		}
		
	}
	
	@Override
	public void run() {
		go();
	}

}
