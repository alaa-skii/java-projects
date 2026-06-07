package web;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/Webpp")
public class Webpp extends HttpServlet{
	protected void doGet(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException
	{
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		out.println("<form action='Webpp' method='get'><input type='text' name='nom'><input type='submit' value='envoyer'></form>");
	}
	@Override
	protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException
	{
		response.setContentType("text/html");
		String name=request.getParameter("nom");
		PrintWriter out=response.getWriter();
		out.println("le nom est "+name);
	}
}