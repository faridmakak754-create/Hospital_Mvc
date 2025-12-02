package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Patient;
import model.PatientDao;


@WebServlet("/PatientRegister")
public class PatientRegister extends HttpServlet 
{
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		Patient p=new Patient();
		
		p.setName(request.getParameter("name"));
		p.setAddress(request.getParameter("address"));
		p.setAge(request.getParameter("age"));
		
		
		boolean saved = PatientDao.save(p);

        if(saved) 
        {
            response.sendRedirect("success.jsp");
        } 
        else 
        {
            response.sendRedirect("patietregister.jsp");
        }
	
	}

}