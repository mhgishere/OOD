package app;

import guilib.Button;

public class GuiApp {
	public static void main(String[] args) {
		Button b = new Button();
		MyEventHandler handler = new MyEventHandler();
		b.addEventHandler(handler);
		// Object of concrete observer needs to be linked with Object of Concrete Subject.
		// registration of observer with subject

		// testing
		b.click();
	}
}
