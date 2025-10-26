package app;

import guilib.Component;
import guilib.EventHandler;

// Concrete Observer in Observer Pattern
public class MyEventHandler implements EventHandler {

	@Override
	public void eventHappened(Component src) {
		System.out.println("Button clicked, taking some action");
	}
}
