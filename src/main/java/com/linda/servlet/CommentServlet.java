package com.linda.servlet;

// CommentServlet.java

import com.linda.dao.CommentDAO;
import com.linda.entity.Comment;
import com.linda.entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * @author: Linda
 * @date: 2026/3/15 13:55
 * @description:
 */
@WebServlet("/comment/*")
public class CommentServlet extends HttpServlet {

    private CommentDAO commentDAO = new CommentDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String pathInfo = req.getPathInfo();

        if (pathInfo.equals("/add")) {
            addComment(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void addComment(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String content = req.getParameter("content");
        int articleId = Integer.parseInt(req.getParameter("articleId"));

        Comment comment = new Comment();
        comment.setContent(content);
        comment.setUserId(user.getId());
        comment.setArticleId(articleId);

        commentDAO.addComment(comment);

        resp.sendRedirect(req.getContextPath() + "/article/view/" + articleId);
    }
}
