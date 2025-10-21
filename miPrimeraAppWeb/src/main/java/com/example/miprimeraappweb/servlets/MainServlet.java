package com.example.miprimeraappweb.servlets;

import com.example.miprimeraappweb.daos.JobDao;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet(name = "MainServlet", value = "")
public class MainServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        JobDao jobDao = new JobDao();
        int maxSalary = jobDao.getMaxSalary();

        String vista = "index.jsp";
        request.setAttribute("maxSalary",maxSalary);
        RequestDispatcher rd = request.getRequestDispatcher(vista);
        rd.forward(request,response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}