package log;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
public class LoginServlet extends HttpServlet {
 /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

protected void doPost(HttpServletRequest request, HttpServletResponse response)
 throws ServletException, IOException {
 String username = request.getParameter("username");
 String password = request.getParameter("password");
 if (username.equals("admin") && password.equals("1234")) {
 HttpSession session = request.getSession();
 session.setAttribute("user", username);
 response.sendRedirect("welcome");
 } else {
 response.setContentType("text/html");
 PrintWriter out = response.getWriter();
 out.println("<h3>Invalid Login</h3>");
 out.println("<a href='login.html'>Try Again</a>");
 }
 }
}