public class WindowsWidgetFactory implements WidgetFactory {

	@Override
	public Button createButton() {
		return new WindowsButton();
	}

	@Override
	public Label createLabel() {
		return new WindowsLabel();
	}

	@Override
	public TextField createTextField() {
		return new WindowsTextField();
	}

	// this is a concrete factory
}
