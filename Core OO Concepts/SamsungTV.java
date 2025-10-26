public class SamsungTV extends TV {

	// all sorts of samsung components - sophisticated stuff
	// 5k lines of code

	// should SamsungTV inherit TV ?
	// SamsungTV author might think that TV is too simple for Samsung's use case.
	// why reuse stuff in TV ? is it worth it ?

	// good practice to use override annotation
	@Override
	public void switchOn() {
		System.out.println("Switching on the Samsung TV ...");
	}

	@Override
	public void switchOff() {
		System.out.println("Switching off the Samsung TV ...");
	}

	@Override
	public RemoteControl createRemoteControl() {
		return new SamsungRemote();
	}

	// In TVApp, SamsungTV object needs to be created instead of TV object
	// on using extends, compilation error in TVApp solved

	// Relationship between SamsungTV and TV is "is-a" relationship => Generalization
	// If TV was an interface, then it would have been Realization

}
