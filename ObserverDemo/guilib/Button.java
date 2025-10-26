package guilib;

// Concrete Subject in Observer Pattern
public class Button extends Component {

	public void click() {
		System.out.println("Button Clicked.... informing handler");
		super.informHandlers();
		// broadcasting the event
	}
}
