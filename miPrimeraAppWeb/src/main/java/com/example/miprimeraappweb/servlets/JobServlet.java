package com.example.miprimeraappweb.servlets;

import com.example.miprimeraappweb.beans.Job;
import com.example.miprimeraappweb.daos.JobDao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

@WebServlet(name = "JobServlet", value = "/JobServlet")
public class JobServlet extends HttpServlet {

    public void doGet(HttpServletRequest request,
                      HttpServletResponse response) throws IOException, ServletException {
        response.setContentType("text/html");

        //saca del modelo
        JobDao jobDao = new JobDao();
        ArrayList<Job> list = jobDao.listar();

        //mandar la lista a la vista -> job/lista.jsp
        String vista = "job/lista.jsp";
        request.setAttribute("lista",list);
        RequestDispatcher rd = request.getRequestDispatcher(vista);
        rd.forward(request,response);

    }

}
