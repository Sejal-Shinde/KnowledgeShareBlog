package com.ksb.servlet;

import com.ksb.dao.BlogDAO;
import com.ksb.model.Blog;
import com.ksb.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/create-blog")
public class CreateBlogServlet extends HttpServlet {
    private BlogDAO blogDAO = new BlogDAO();
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        User user = (User) s.getAttribute("user");
        String title = req.getParameter("title");
        String content = req.getParameter("content");
        Blog blog = new Blog();
        blog.setUserId(user.getId());
        blog.setTitle(title);
        blog.setContent(content);
        try {
            blogDAO.create(blog);
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/createBlog.jsp?error=1");
        }
    }
}
