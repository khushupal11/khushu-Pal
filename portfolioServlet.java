import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.ServletException;

public class portfolioServlet extends HttpServlet{
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        response.setContentType("text/html");
        PrintWriter out=response.getWriter();

        out.println("<html>");
        out.println("<head>My Portfolio</head>");
        out.println("<h1> Welcome to my portfolio </h1>");
        out.println("<img src='WIN_20250829_14_25_40_Pro.jpg' width='150' height='150'>");
        out.println("About Me");
        out.println("<h2> Skills </h2>");
        out.println("<ul>");
        out.println("<li>java<li>");
        out.println("<li>python<li>");
        out.println("<li>html<li>");
        out.println("<li>css<li>");
        out.println("<li>js<li>");
        out.println("<li>c<li>");
        out.println("<h2>");
        out.println("<a href='htghgj' >Project 1</a>");
        out.println("<a href='htghgj' >Project 2</a>");
        out.println("<h2> Contact me</h2>");

        out.println("<form method='post' action='portfolio'> ");
        out.println("Name: <input type='text' name='username'> <br> <br> ");
        out.println("Email: <input type='email' name='Email'> <br> <br> ");
        out.println("<input type='submit' value='submit' ");
        out.println("</form>");
        out.println("</body>");
        out.println("</html>");
    }
    protected void doPost(HttpServletRequest request , HttpServletResponse response) throws ServletException, IOException{
        String name= request.getParameter("username");
        String email=request.getParameter("email");

        response.setContentType("text/html");
        PrintWriter out=response.getWriter();

        out.println("<h2> Thank you kid"+name+"</h2> ");
        out.println("<p> We will contact you at "+email+" </p>");
    }
}
