package before;

import timerapi.Timer;

public class TimedDoor extends Door {
	public TimedDoor() {
		Timer t = new Timer();
		// t.schedule(this, "now", 100L);
		// The above line does not compile because TimedDoor is not a TimerTask.
		// The Timer class expects an instance of TimerTask (or its abstraction).
		// Hence, the types are incompatible.
	}

	public void makeSound() {
		while(isOpen()) {
			java.awt.Toolkit.getDefaultToolkit().beep();
		}
	}
}
