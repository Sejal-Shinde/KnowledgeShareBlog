package com.ksb.servlet;

import com.ksb.dao.BlogDAO;
import com.ksb.model.Blog;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/view-blog")
public class ViewBlogServlet extends HttpServlet {
    private BlogDAO blogDAO = new BlogDAO();
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idStr = req.getParameter("id");
        try {
            int id = Integer.parseInt(idStr);
            Blog b = blogDAO.findById(id);
            req.setAttribute("blog", b);
            req.getRequestDispatcher("/viewBlog.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
        }
    }
}
