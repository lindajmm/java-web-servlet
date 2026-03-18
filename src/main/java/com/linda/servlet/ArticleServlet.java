package com.linda.servlet;


import com.linda.dao.ArticleDAO;
import com.linda.entity.Article;
import com.linda.entity.PageBean;
import com.linda.entity.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
// ArticleServlet.java
/**
 * @author: Linda
 * @date: 2026/3/15 13:53
 * @description:
 */

@WebServlet("/article/*")
public class ArticleServlet extends HttpServlet {

    private ArticleDAO articleDAO = new ArticleDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String pathInfo = req.getPathInfo();

        if (pathInfo == null || pathInfo.equals("/")) {
            listArticles(req, resp);
        } else if (pathInfo.equals("/list")) {
            listArticles(req, resp);
        } else if (pathInfo.equals("/add")) {
            showAddForm(req, resp);
        } else if (pathInfo.startsWith("/view/")) {
            viewArticle(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String pathInfo = req.getPathInfo();

        if (pathInfo.equals("/add")) {
            addArticle(req, resp);
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void listArticles(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int page = 1;
        String pageStr = req.getParameter("page");
        if (pageStr != null && !pageStr.isEmpty()) {
            page = Integer.parseInt(pageStr);
        }

        int pageSize = 5; // 每页显示5篇文章
        PageBean<Article> pageBean = articleDAO.getArticlesByPage(page, pageSize);

        req.setAttribute("pageBean", pageBean);
        req.getRequestDispatcher("/WEB-INF/jsp/article/list.jsp").forward(req, resp);
    }

    private void showAddForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        if (session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        req.getRequestDispatcher("/WEB-INF/jsp/article/add.jsp").forward(req, resp);
    }

    private void addArticle(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String title = req.getParameter("title");
        String content = req.getParameter("content");

        Article article = new Article();
        article.setTitle(title);
        article.setContent(content);
        article.setUserId(user.getId());

        if (articleDAO.addArticle(article)) {
            resp.sendRedirect(req.getContextPath() + "/article/list");
        } else {
            req.setAttribute("error", "发布失败，请重试");
            req.getRequestDispatcher("/WEB-INF/jsp/article/add.jsp").forward(req, resp);
        }
    }

    private void viewArticle(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String pathInfo = req.getPathInfo();
        String idStr = pathInfo.substring(6); // 去掉 "/view/"

        try {
            int id = Integer.parseInt(idStr);
            Article article = articleDAO.getArticleById(id);

            if (article == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            req.setAttribute("article", article);
            req.getRequestDispatcher("/WEB-INF/jsp/article/view.jsp").forward(req, resp);

        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
