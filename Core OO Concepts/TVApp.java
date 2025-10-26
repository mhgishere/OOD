public class TVApp {

	// javac HelloWorld.java creates a bytecode file named HelloWorld.class
	// run it with java HelloWorld
	public static void main(String[] args) {
		// TV tvObj = new TV();
		// tvObj has access to thermometer, fan, etc.
		// internal implementation needs to be abstracted -> use private / public

		// SamsungTV tvObj = new SamsungTV();
		SonyTV tvObj = new SonyTV();

		Person p = new Person();
		p.spendEvening(tvObj);
		// spendEvening accepts TV but not SamsungTV
		// we know samsungTV is a TV but java compiler doesn't know about it
		// hence we aren't able to use object of SamsungTV in place of TV
		// this is where inheritance comes in
		// inheritance should not have been viewed only from a prism of code reuse
		// author of SamsungTV should have thought of "is-a" relationship aspect
		// SamsungTV is a TV. This is called type substitution (actual use of inheritance).
		// A year later, a new class Sony TV launched -> no changes needed in Person class
	}
}
