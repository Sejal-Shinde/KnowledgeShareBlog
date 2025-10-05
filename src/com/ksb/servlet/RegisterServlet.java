package com.ksb.servlet;

import com.ksb.dao.UserDAO;
import com.ksb.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        User user = new User();
        user.setUsername(username); user.setEmail(email); user.setPassword(password);
        try {
            boolean ok = userDAO.register(user);
            if (ok) {
                resp.sendRedirect(req.getContextPath() + "/login.jsp?msg=registered");
            } else {
                resp.sendRedirect(req.getContextPath() + "/register.jsp?error=1");
            }
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/register.jsp?error=1");
        }
    }
}
