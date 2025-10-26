public class SonyTV extends TV {
	public void switchOn() {
		System.out.println("Switching on the Sony TV ...");
		// PowerSupply ps = new PowerSupply();
		// PowerSupply ps = PowerSupply.instanceOfPowerSupply;
		PowerSupply ps = PowerSupply.getInstanceOfPowerSupply();

		// doing something with power supply
		// ps.getDiscomConnection();
	}

	public void switchOff() {
		System.out.println("Switching off the Sony TV ...");
	}

	@Override
	public RemoteControl createRemoteControl() {
		return new SonyRemote();
	}
}
