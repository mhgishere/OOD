// Since abstract method is present, class also becomes abstract.
public abstract class TV {
	// String used to keep things simple, and not creating classes for each component
	private String panel, speaker;
    // private String fan, thermometer;

	TemperatureController tc = new TemperatureController();
	// Relationship between TV and TemperatureController is "has-a" relationship => Composite Aggregation
	// Aggregation since TemperatureController is part of TV
	// Composite since object of TemperatureController cannot exist without object of TV (exclusive ownership)


	public TV () {
		// controlTemp(50, 30);
		tc.controlTemp(50, 30);
	}

	public void switchOn() {
		// PowerSupply ps = new PowerSupply();
		// Creating a new object of power supply everytime -> fairly expensive task
		// If this power supply object uses composite aggregation for all it's internal components,
		// the creating a new power supply object will create a new UPS connection, discom connection, etc. every time.
		// In real life, we require only one power supply. But numerous instances of power supply are getting created.
		// How do we ensure that all TVs are using the same power supply?
		// We do have a concept of global variable - but it is not possible in pure OOP language.
		// If programmer of PowerSupply class is allowing the users to create objects of PowerSupply by invoking the constructor,
		// then each user might create their own object.
		// TV, SamsungTV, SonyTV are users (clients) for Power Supply, each is creating its own object of power supply.
		// Each device in a house can't have different power supply.
		// The author for PowerSupply can't control TV, Samsung TV, Sony TV, etc.
		// 'new' is nothing but invocation of constructor.
		// Every class must have a constructor.
		// Solution - private constructor, clients can't create their own object.
		// But now even one object (which we require) cannot be created.

		// PowerSupply ps = PowerSupply.instanceOfPowerSupply;
		// Closest to Global variables in Java is Static variables - no object is required to access it - one single copy.
		// But still we have a problem, if some mischievous programmer does PowerSupply.instance = null, then instance is lost permanently.

		PowerSupply ps = PowerSupply.getInstanceOfPowerSupply();
		// One solution is to use the final keyword, so that instanceOfPowerSupply cannot be modified.
		// Another solution is to not provide a setter function to modify the instance. [Encapsulation - make static variable private].
		// Suppose the instantiation needs to be delayed until the object is requested by a client, then instantiate it in the get method.
		// This is Singleton Pattern

		// ps.getDiscomConnection();

		System.out.println("Switching on the TV ...");
	}

	public void switchOff() {
		System.out.println(" Switching off the TV ...");
	}

	protected void controlTemp(int high, int low) {
		// constantly loop and on/off fan
	}

//	public RemoteControl createRemoteControl() {
//		// Here we don't know which remote control to instantiate.
//	    // Base class (TV) should not depend on child classes SamsungTV, SonyTV.
//		RemoteControl rc = null;
//		if(this instanceof SamsungTV)
//			rc = new SamsungRemote();
//		else if(this instanceof SonyTV)
//			rc = new SonyRemote();
//		return rc;
//
//		// From client pov this looks ok but OCP is violated here.
//		// DIP states that abstraction shouldn't depend on details (violation).
//		// Abstraction is TV and SamsungRemote, SonyRemote are details.
//	}

	public abstract RemoteControl createRemoteControl();
	// Make it as a pure virtual function (abstract method).
	// This function is present in all 3 TV's -> Samsung, Sony, Mi.
}
