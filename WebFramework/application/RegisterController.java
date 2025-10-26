package application;

import framework.Controller;
import framework.RequestMapping;
import webserverapi.HttpServletRequest;
import webserverapi.HttpServletResponse;

// classes handling incoming requests are referred as controller classes
// concrete commands
@RequestMapping("/register")
public class RegisterController implements Controller {

	// This was used when Controller interface was not present and we were violating SRP
	public void register(HttpServletRequest request, HttpServletResponse response) {

	}

	@Override
	public void handleRequest(HttpServletRequest request, HttpServletResponse response) {

	}
}
