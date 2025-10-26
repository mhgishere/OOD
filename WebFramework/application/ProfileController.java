package application;

import framework.Controller;
import framework.RequestMapping;
import webserverapi.HttpServletRequest;
import webserverapi.HttpServletResponse;

// concrete commands
@RequestMapping("/profile")
public class ProfileController implements Controller {

	// This was used when Controller interface was not present and we were violating SRP
	public void viewProfile(HttpServletRequest request, HttpServletResponse response) {

	}

	@Override
	public void handleRequest(HttpServletRequest request, HttpServletResponse response) {

	}
}
