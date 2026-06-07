package web;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import jakarta.servlet.annotation.*;
 @WebServlet("/MotDePass")
public class MotDePass extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
	{
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		out.println("<html><body><h1>complet les champs:</h1>"
				+"<form action='MotDePass' method='post'>"+
				   "<p>email:<input type='text' name='user1'></p>"
				+"<p>mot de pass <input type='text' name='password1'></p>"
				+"<p> <input type='submit' value='submit'></p></form>"
				   +"</body></html>");
		
	}
	protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
	{
		PrintWriter outpost=response.getWriter();
		response.setContentType("Text/html");
		String nom1=request.getParameter("user1");
		String psd1=request.getParameter("password1");
		outpost.println("user="+nom1+" ... mot de passe="+psd1);
		if(psd1.equals("123"))
		outpost.println("<h1>Bienvenu"+nom1+"</h1>");
		else
		doGet(request, response);
		
	}
}