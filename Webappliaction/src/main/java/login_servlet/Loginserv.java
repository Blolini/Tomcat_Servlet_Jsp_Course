package login_servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Loginserv
 */
@WebServlet("/Loginserv")
public class Loginserv extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Loginserv() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		                String un = request.getParameter("username");
		                String up=request.getParameter("password");
		                
		                
		               response.setContentType("text/html");
		               
		               PrintWriter out=  response.getWriter();
		               
		               if("sadar".equals(un) && "sadar@123".equals(up)) {
		            	   response.sendRedirect("Welcome_page.jsp");
		               }
		               else {
		            	   out.println("<h1 style='color:red'>Sorry Wrong Password please try Again!!!!<h1>");
		            	   RequestDispatcher req= request.getRequestDispatcher("Index.jsp");
		            	   req.include(request, response);
		               }
		               
		               
		
		
		
	}

}
