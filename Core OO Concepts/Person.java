public class Person {

	// Team favouriteIPLTeam;
	// Association (instance variable) - person has a favourite IPL team

	// Relationship between Person and TV => Dependency (uses)

	public void spendEvening(TV tv) {
		tv.switchOn();
		// polymorphic method call / method is called polymorphically

		// Everything is a reference in java (in cpp, TV *tv)
		// which method will be executed ? base class or derived class
		// version present in the class of the object passed -> if Samsung passed then Samsung function called.
		// when this class is compiled, compiler can't be sure of which "switchOn" method will be invoked.
		// decision is made at run-time based on which tv is passed, hence run-time polymorphism.

		// In C++, make methods virtual in TV to enable run-time polymorphism (telling compiler that method can be overridden)
		// In Java, C# -> By default virtual

		tv.switchOff();

		// Liskov Substitution Principle (LSP)
		// If a class is derived from another class, then it should be substitutable for its base class.
		// TV is base class, SonyTV, SamsungTV are subclasses
		// Does programmer of Person class have idea of SonyTV / SamsungTV ? -> NO
		// Ultimately this method (switchOff) is reaching to SamsungTV / SonyTV (since method is overridden).
		// They are substituting TV

		// when switchOff is called for MiTV, it is actually increasing volume (not switching off).
		// author of Person doesn't know about MiTV
		// this is a violation of LSP



		// How to create an object from a class -> call the constructor
		// RemoteControl rc = new RemoteControl();
		// Above line won't work. Shouldn't we not be using Samsung Remote / Sony Remote ?
		// Which one to instantiate ? -> depends on type of TV
		// When we are writing code, we don't know which TV it is.

//		RemoteControl rc = null;
//		if(tv instanceof SamsungTV)
//			rc = new SamsungRemote();
//		else if(tv instanceof SonyTV)
//			rc = new SonyRemote();

		// Above snippet seems to solve the issue but Open Closed Principle is violated.
		// We are violating DIP as well since we are not depending on abstractions and depending on concrete class.
		// SRP also violated, decision related to choice of Remote should not be in Person class.
		// Naturally, Remote comes with the TV.
		// This responsibility of instantiating remote control should be given to TV.

//		rc.switchOn();
//		rc.switchOff();

		RemoteControl rc = tv.createRemoteControl();
		// This issue is not solved if we have if-else construct present in TV class.
		// Polymorphic function call
		// Now, Person is dependent only on abstraction (TV and Remote Control), not depending on concrete classes.
		// This can be seen as a polymorphic constructor call.

		// Problem - We wanted to create an object but didn't know which concrete class to instantiate.
		// This is Factory Method Pattern.

	}
}
