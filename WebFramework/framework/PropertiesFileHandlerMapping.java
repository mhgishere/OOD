package framework;

import java.util.ResourceBundle;

public class PropertiesFileHandlerMapping implements HandlerMapping {

	@Override
	public Controller getHandler(String uri) {
		Controller c = null;
		try{
			ResourceBundle rb = ResourceBundle.getBundle("controller");
			String className = rb.getString(uri);
			c = (Controller)Class.forName(className).newInstance();
		} catch(Exception e) {
			e.printStackTrace();
		}
		return c;
	}
}
