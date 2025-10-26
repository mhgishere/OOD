package framework;

import webserverapi.HttpServletRequest;
import webserverapi.HttpServletResponse;

// Command Interface
public interface Controller {
	public void handleRequest(HttpServletRequest request, HttpServletResponse response);
}
