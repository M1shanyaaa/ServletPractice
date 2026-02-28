package beans.servlets.controller;

import beans.servlets.service.ClientService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
        request.getRequestDispatcher("register.html").forward(request, response);

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        String login = request.getParameter("username");
        String rawPassword = request.getParameter("password");

        //Констект створюється у JdbcExecutor
        ClientService service = (ClientService) getServletContext().getAttribute("clientService");

        service.createNewClient(login, rawPassword);

        response.sendRedirect(request.getContextPath() + "/hello?name=" + login);
    }


}