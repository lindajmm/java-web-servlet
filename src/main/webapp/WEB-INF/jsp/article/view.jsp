<%-- /WEB-INF/jsp/article/view.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.linda.entity.User" %>
<%@ page import="com.linda.dao.CommentDAO" %>
<%@ page import="java.util.List" %>
<%@ page import="com.linda.entity.Comment" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${article.title} - 博客系统</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f5f5f5; }
        .container { max-width: 800px; margin: 0 auto; }
        .header { background: white; padding: 20px; border-radius: 5px; margin-bottom: 20px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); display: flex; justify-content: space-between; align-items: center; }
        .header h1 { margin: 0; color: #333; }
        .nav a { margin-left: 15px; color: #007bff; text-decoration: none; }
        .nav a:hover { text-decoration: underline; }
        .article { background: white; padding: 30px; border-radius: 5px; margin-bottom: 20px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        .article h2 { margin-top: 0; color: #333; }
        .article-meta { color: #999; font-size: 14px; margin: 10px 0 20px 0; padding-bottom: 10px; border-bottom: 1px solid #eee; }
        .article-content { color: #666; line-height: 1.8; }
        .comments { background: white; padding: 30px; border-radius: 5px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        .comments h3 { margin-top: 0; color: #333; }
        .comment { padding: 15px 0; border-bottom: 1px solid #eee; }
        .comment:last-child { border-bottom: none; }
        .comment-meta { color: #999; font-size: 14px; margin-bottom: 5px; }
        .comment-content { color: #666; }
        .comment-form { margin-top: 20px; }
        .comment-form textarea { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; margin-bottom: 10px; resize: vertical; }
        .comment-form button { padding: 10px 20px; background: #007bff; color: white; border: none; border-radius: 4px; cursor: pointer; }
        .comment-form button:hover { background: #0056b3; }
    </style>
</head>
<body>
    <%
        User user = (User) session.getAttribute("user");
        CommentDAO commentDAO = new CommentDAO();
        List<Comment> comments = commentDAO.getCommentsByArticleId(((com.linda.entity.Article)request.getAttribute("article")).getId());
        request.setAttribute("comments", comments);
    %>

    <div class="container">
        <div class="header">
            <h1>博客系统</h1>
            <div class="nav">
                <span>欢迎，<%= user.getUsername() %></span>
                <a href="${pageContext.request.contextPath}/article/list">返回首页</a>
                <a href="${pageContext.request.contextPath}/logout">退出</a>
            </div>
        </div>

        <div class="article">
            <h2>${article.title}</h2>
            <div class="article-meta">
                作者：${article.username} |
                发布时间：${article.createdTime} |
                最后更新：${article.updatedTime}
            </div>
            <div class="article-content">
                ${article.content}
            </div>
        </div>

        <div class="comments">
            <h3>评论 (<%= comments.size() %>)</h3>

            <c:forEach items="${comments}" var="comment">
                <div class="comment">
                    <div class="comment-meta">
                        ${comment.username} 发表于 ${comment.createdTime}
                    </div>
                    <div class="comment-content">
                        ${comment.content}
                    </div>
                </div>
            </c:forEach>

            <div class="comment-form">
                <h4>发表评论</h4>
                <form method="post" action="${pageContext.request.contextPath}/comment/add">
                    <input type="hidden" name="articleId" value="${article.id}">
                    <textarea name="content" rows="3" placeholder="说点什么..." required></textarea>
                    <button type="submit">发表评论</button>
                </form>
            </div>
        </div>
    </div>
</body>
</html>