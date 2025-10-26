public class GuiApp {

//	static void setUpUi() {
//		// Button b = new WindowsButton();
//		// No hardcoding specific to windows or mac
//		// In factory family of patterns, the client wants to get an object without knowing the concrete class.
//
//		// Also, windows button + mac label might cause issue if we declare it here.
//		// Hence, create widget Factory
//	}

	// WidgetFactory -> Abstract Factory
	// MacWidgetFactory, WindowsWidgetFactory -> Concrete Factory
	static void setUpUi(WidgetFactory fac) {
		Button b = fac.createButton();
		Label l = fac.createLabel();
	}
	// family of products (Windows, Mac)

	public static void main(String[] args) {
		WidgetFactory wf = new MacWidgetFactory();
		setUpUi(wf);
	}
}
