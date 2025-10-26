package guilib;

import java.util.ArrayList;
import java.util.List;

// Subject in Observer Pattern
public class Component {
	List<EventHandler> handlers = new ArrayList<>();

	public void addEventHandler(EventHandler h){
		handlers.add(h);
	}

	protected void informHandlers() {
		for(EventHandler h : handlers) {
			h.eventHappened(this);
		}
	}
}
