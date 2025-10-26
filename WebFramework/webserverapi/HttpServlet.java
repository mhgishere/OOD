package webserverapi;

// Any class that extends HttpServlet is a servlet
public class HttpServlet {

	public void init() {}
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {}
	public String getInitParameter(String name) {
		// read from config and return value
		return null;
	}
}
