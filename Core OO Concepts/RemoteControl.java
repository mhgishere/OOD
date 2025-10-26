// When was the last time when we walked up from couch to the TV to switch on / off using buttons.
// We want to operate the TV (on / off) via remote control. Let's introduce this in code (abstraction of a remote control).
public interface RemoteControl {
	void switchOn();
	void switchOff();
	// We have Remote Controls specific to a manufacturer
}
