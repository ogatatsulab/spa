package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet( "/hello" )
public class HelloServlet extends HttpServlet {
  
  protected void doPost( HttpServletRequest request, HttpServletResponse response )
      throws ServletException, IOException {
    
    String name = request.getParameter( "name" );
    request.setAttribute( "message", "こんにちは、" + name + "さん！" );
    RequestDispatcher dispatcher = request.getRequestDispatcher( "index.jsp" );
    dispatcher.forward( request, response );
  }
  
  protected void doGet( HttpServletRequest request, HttpServletResponse response )
      throws ServletException, IOException {
    
    this.doPost( request, response );
  }

}
