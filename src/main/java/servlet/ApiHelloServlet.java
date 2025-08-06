package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet( "/spahello" )
public class ApiHelloServlet extends HttpServlet {
  
  protected void doPost( HttpServletRequest request, HttpServletResponse response )
      throws ServletException, IOException {
    String name = request.getParameter( "name" );

    response.setContentType( "application/json;charset=UTF-8" );
    PrintWriter out = response.getWriter();
    out.print( "{\"message\": \"こんにちは、" + name + "さん！\"}" );
  }
  
  protected void doGet( HttpServletRequest request, HttpServletResponse response )
      throws ServletException, IOException {
    
    this.doPost( request, response );
  }

}
