public class PowerSupply {
	private int currentVoltage;
	private String UPSConnection, discomConnection;

//	private static PowerSupply instanceOfPowerSupply = new PowerSupply();
	private static PowerSupply instanceOfPowerSupply;

	private PowerSupply() {

	}

	public static PowerSupply getInstanceOfPowerSupply() {
		if(instanceOfPowerSupply == null)
			instanceOfPowerSupply = new PowerSupply();

		return instanceOfPowerSupply;
	}


	public int getCurrentVoltage() {
		return currentVoltage;
	}

	public void setCurrentVoltage(int currentVoltage) {
		this.currentVoltage = currentVoltage;
	}

	public String getUPSConnection() {
		return UPSConnection;
	}

	public void setUPSConnection(String UPSConnection) {
		this.UPSConnection = UPSConnection;
	}

	public String getDiscomConnection() {
		return discomConnection;
	}

	public void setDiscomConnection(String discomConnection) {
		this.discomConnection = discomConnection;
	}

}
