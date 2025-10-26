// LSP - Liskov Substitution Principle
public class MiTV extends TV {
	@Override
	public void switchOff() {
		// System.out.println("Switching off the Mi TV ...");
		volumeUp(); // LSP Violation
		// when methods are overridden, we are free to change how the logic is written but not what the method does
		// we can't change meaning of switchOff
	}

	@Override
	public RemoteControl createRemoteControl() {
		return new MiRemote();
	}

	private void volumeUp() {
		// logic to increase volume
	}
}
