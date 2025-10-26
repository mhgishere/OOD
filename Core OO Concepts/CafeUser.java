public class CafeUser {
	public static void main(String[] args) {
		Cafeteria cafe;
		// TVs abstraction is part of Cafeteria's abstraction if Cafe extends TV
		// cafeUser can access switchOn -> wierd nonsense (concern of James Ghostling)
		// hence inheritance should not be used "just because" we want to reuse code

		// If an object of TemperatureController is created here, and it is passed to two cafeteria objects via their constructors,
		// then both cafeterias will share the same TemperatureController object.
	}
}
