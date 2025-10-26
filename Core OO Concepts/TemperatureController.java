public class TemperatureController {

	private String fan, thermometer;

	// needs to be reused in both TV and Cafeteria
	// maybe both can extend this class
	// But Cafeteria is a Temp controller, TV is a Temp controller -> not making sense
	// In real world, TV "has a" temp controller
	public void controlTemp(int high, int low) {

	}
}
