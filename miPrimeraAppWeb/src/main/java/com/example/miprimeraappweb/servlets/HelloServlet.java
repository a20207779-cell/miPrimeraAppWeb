package com.example.miprimeraappweb.servlets;

import java.io.*;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

// [protocolo+socket]    / [proyecto] / [ruta]
// http://localhost:8080 /            / hello-servlet
@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {

    //solo para el método GET
    public void doGet(HttpServletRequest request,
                      HttpServletResponse response) throws IOException {

        response.setContentType("text/html");

        // Hello
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Hola mundo</h1>");
        out.println("<h2>Hola Alex</h2>");
        out.println("</body></html>");
    }

}