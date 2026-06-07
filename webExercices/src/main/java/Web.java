
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.*;

@WebServlet("/Web")
public class Web extends HttpServlet {
	
protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
{
	response.setContentType("text/html");
	PrintWriter out=response.getWriter();
	out.println("<h1>heelo world</h1>");
	out.println("<form method='post' action=''>");
	out.println("user:<input type='text' name='user'><br>");
	out.println("password:<input type='password' name='mtps'><br>");
	out.println("<input type='submit' name='sub' value='submit'><br>");
	out.println("</form>");
}
protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
{
	response.setContentType("text/html");
	PrintWriter out=response.getWriter();
	String user=request.getParameter("user");
	out.println("hello "+user);
	doGet(request,response);
	
}

}
