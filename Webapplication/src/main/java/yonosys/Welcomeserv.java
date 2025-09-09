package yonosys;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class Welcomeserv
 */
@WebServlet("/Welcomeserv")
public class Welcomeserv extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	
		response.setContentType("text/html");
		PrintWriter hpage=response.getWriter();
		hpage.println("<center><h1>WELCOME YONOSYS</h1></center>");
		hpage.println("<center><h2>CTO:Sadar singh</h2></center>");
		hpage.println("<center><form><input type=text placeholder=Enteryourname></input></form></center>");
	}

}
