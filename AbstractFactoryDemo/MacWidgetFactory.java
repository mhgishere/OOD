public class MacWidgetFactory implements WidgetFactory {

	@Override
	public Button createButton() {
		return new MacButton();
	}

	@Override
	public Label createLabel() {
		return new MacLabel();
	}

	@Override
	public TextField createTextField() {
		return new MacTextField();
	}
}
