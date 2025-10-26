public class Cafeteria {

	// has-a relationship
	TemperatureController tc = new TemperatureController();
	// composite aggregation

	// Here, if tc is received from a constructor, then it would be aggregation.
	// Destruction of Cafeteria object does not affect TemperatureController object.

	public Cafeteria() {
		// problem seems to be solved using Inheritance (extending TV and using controlTemp method in it)
		// but methods like switchOn and switchOff also there which are not applicable to cafeteria

		// super.controlTemp(30, 20);
		tc.controlTemp(30, 20);
		// reusing code, not re-inventing the wheel without using inheritance
		// now this makes sense
		// cafeteria "contains" a temp controller. This is called containment / composition.
	}
}
