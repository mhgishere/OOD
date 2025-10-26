package framework;

import java.util.ResourceBundle;

import webserverapi.HttpServlet;
import webserverapi.HttpServletRequest;
import webserverapi.HttpServletResponse;
import webserverapi.IOException;
import webserverapi.ServletException;

// Webserver Tomcat takes care of handing over the requests to the dispatch servlet
public class DispatcherServlet extends HttpServlet {
	HandlerMapping mapping;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// How to distinguish and route the requests from here ? => Using URI
		String uri = request.getRequestURI();
		if(uri.endsWith("/register")) {
			// retrieve user details from requests
			// validate input data
			// check availability of user ID
			// perform registration
			// send success or failure data in response

			// new RegisterController().register(request, response);
		}
		else if(uri.endsWith("/profile")) {
			// retrieve user id from request param
			// call backend to fetch user details
			// send user details in response

			// new ProfileController().viewProfile(request, response);
		}

		// The above design violates both OCP and SRP.
		// It becomes a God Class - a class with too many responsibilities, without which the entire application would fail.
		// If we extract the individual logic blocks from the long if-else constructs into separate classes, the SRP violation is resolved to some extent.
		// However, OCP is still being violated, because every time we need to add a new condition or mapping, this class must be modified.

		// We need here is a proper mapping mechanism from URI → Class. This can be achieved through an XML / configuration file, or
		// a HashMap-based registry, so that new mappings can be added without modifying the central code.

		// Instead of using a if-else construct, we can introduce a getHandler(uri) method.
		// The exact logic of getHandler is not our concern here
		Controller handler = getHandler(uri);
		// All controller classes must implement a common interface (abstraction), ensuring a uniform contract.
		handler.handleRequest(request, response);
		// The handleRequest call is then dispatched polymorphically, which means OCP is no longer violated.
		// This approach follows the Command Pattern
		// A request is issued without knowing which specific operation will be executed or which receiver will handle it (loose coupling).

		// Strategy Pattern
		Controller strategyHandler = mapping.getHandler(uri);
	}

	private Controller getHandler(String uri) {
		// Approach 1: Load the handler mapping from a configuration file.
		// Developers can update controller.properties when introducing a new URI.

		// Approach 2: Use annotations to discover and map handlers dynamically.

		int configStyle = 0; // 1 = config file, 2 = annotations

		Controller c = null;
		if(configStyle == 1) {
			try{
				ResourceBundle rb = ResourceBundle.getBundle("controller");
				String className = rb.getString(uri);
				c = (Controller)Class.forName(className).newInstance();
			} catch(Exception e) {
				e.printStackTrace();
			}
		} else if(configStyle == 2) {
			// TODO: Implement annotation-based handler discovery logic here
		}

		// This method violates OCP and SRP because new configuration styles require modifying this method.
		// A better approach is to encapsulate these strategies separately and make them interchangeable.
		// Applying the Strategy Pattern allows plugging in new handler resolution algorithms without modifying this core method.
		return c;
	}

	// For simplicity, we are routing POST requests to GET handler
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
