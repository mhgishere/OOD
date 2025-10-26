package framework;

// Strategy Interface
public interface HandlerMapping {
	public Controller getHandler(String uri);
}
