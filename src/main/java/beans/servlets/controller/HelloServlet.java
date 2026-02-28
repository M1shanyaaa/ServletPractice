package beans.servlets.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("name");
        if (name == null) name = "Guest";

        if (name == null || name.isEmpty()) {
            name = "Шановний гостю";
        }

        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Головна сторінка</title></head>");
        out.println("<body>");
        out.println("<h1>Ласкаво просимо, " + name + "! 👋</h1>");
        out.println("<p>Це ваша персональна домашня сторінка.</p>");
        out.println("</body>");
        out.println("</html>");
    }
}