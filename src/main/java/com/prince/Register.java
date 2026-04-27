package com.prince;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Properties;

import com.sun.jdi.connect.spi.Connection;

@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	 
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter(); 
		
		String n=request.getParameter("userName");  
		String p=request.getParameter("userPass");  
		String e=request.getParameter("userEmail");  
		String c=request.getParameter("userCountry"); 
		Properties prop = new Properties();
		
		try {
		InputStream input = getServletContext().getResourceAsStream("/WEB-INF/db.properties");
		

        if (input == null) {
            out.print("db.properties file not found!");
            return;
        } 
		prop.load(input);
		String url = prop.getProperty("db.url");
		String user = prop.getProperty("db.username");
		String pass = prop.getProperty("db.password");


			  Class.forName("com.mysql.cj.jdbc.Driver");
			
			java.sql.Connection con = DriverManager.getConnection(
					url, user, pass 
					);;
			
					 PreparedStatement ps = con.prepareStatement(
				                "INSERT INTO registeruser (name, pass, email, country) VALUES (?, ?, ?, ?)"
				            );
			
			ps.setString(1,n);  
			ps.setString(2,p);  
			ps.setString(3,e); 
			ps.setString(4,c); 
			
			int i=ps.executeUpdate();  
			if(i>0)  
			out.print("You are successfully registered...");  
			
		}catch(Exception erro) {
			PrintWriter pw = response.getWriter();
			out.print(erro);
			
			
			
		}
		out.close();
		
	}

}
