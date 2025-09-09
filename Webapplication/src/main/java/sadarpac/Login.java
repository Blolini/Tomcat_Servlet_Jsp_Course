package sadarpac;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Login
 */
@WebServlet("/Login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		   response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        String uid = request.getParameter("Username1");
	        String pd = request.getParameter("password1");

	        if ("sadar".equals(uid) && "sadar123".equals(pd)) {
	            RequestDispatcher rd = request.getRequestDispatcher("/wl.jsp");
	            rd.forward(request, response);
	        } else {
	            out.println("<html><body>");
	            out.println("<h3 style='color:red;'>Sorry, wrong username or password.</h3>");
	            out.println("<a href='index.jsp'>Try Again</a>");
	            out.println("</body></html>");
	        }

	        out.close();
	    }
	


	}


