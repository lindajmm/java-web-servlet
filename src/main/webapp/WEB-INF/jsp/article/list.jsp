<%-- /WEB-INF/jsp/article/list.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.linda.entity.User" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>文章列表 - 博客系统</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f5f5f5; }
        .container { max-width: 800px; margin: 0 auto; }
        .header { background: white; padding: 20px; border-radius: 5px; margin-bottom: 20px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); display: flex; justify-content: space-between; align-items: center; }
        .header h1 { margin: 0; color: #333; }
        .nav a { margin-left: 15px; color: #007bff; text-decoration: none; }
        .nav a:hover { text-decoration: underline; }
        .article { background: white; padding: 20px; border-radius: 5px; margin-bottom: 20px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        .article h3 { margin-top: 0; color: #333; }
        .article h3 a { color: #007bff; text-decoration: none; }
        .article h3 a:hover { text-decoration: underline; }
        .article-meta { color: #999; font-size: 14px; margin: 10px 0; }
        .article-content { color: #666; line-height: 1.6; }
        .pagination { text-align: center; margin-top: 20px; }
        .pagination a { display: inline-block; padding: 8px 12px; margin: 0 5px; background: white; border: 1px solid #ddd; color: #333; text-decoration: none; border-radius: 4px; }
        .pagination a:hover { background: #f5f5f5; }
        .pagination .current { display: inline-block; padding: 8px 12px; margin: 0 5px; background: #007bff; border: 1px solid #007bff; color: white; border-radius: 4px; }
        .btn { display: inline-block; padding: 10px 20px; background: #007bff; color: white; text-decoration: none; border-radius: 4px; }
        .btn:hover { background: #0056b3; }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>博客系统</h1>
            <div class="nav">
                <span>欢迎，<%= ((User)session.getAttribute("user")).getUsername() %></span>
                <a href="${pageContext.request.contextPath}/article/add">写文章</a>
                <a href="${pageContext.request.contextPath}/logout">退出</a>
            </div>
        </div>

        <c:forEach items="${pageBean.data}" var="article">
            <div class="article">
                <h3><a href="${pageContext.request.contextPath}/article/view/${article.id}">${article.title}</a></h3>
                <div class="article-meta">
                    作者：${article.username} |
                    发布时间：${article.createdTime} |
                    评论：${article.commentCount}
                </div>
                <div class="article-content">
                    ${article.content.length() > 200 ? article.content.substring(0, 200).concat('...') : article.content}
                </div>
            </div>
        </c:forEach>

        <div class="pagination">
            <c:if test="${pageBean.currentPage > 1}">
                <a href="${pageContext.request.contextPath}/article/list?page=${pageBean.currentPage - 1}">上一页</a>
            </c:if>

            <c:forEach begin="1" end="${pageBean.totalPage}" var="i">
                <c:choose>
                    <c:when test="${i == pageBean.currentPage}">
                        <span class="current">${i}</span>
                    </c:when>
                    <c:otherwise>
                        <a href="${pageContext.request.contextPath}/article/list?page=${i}">${i}</a>
                    </c:otherwise>
                </c:choose>
            </c:forEach>

            <c:if test="${pageBean.currentPage < pageBean.totalPage}">
                <a href="${pageContext.request.contextPath}/article/list?page=${pageBean.currentPage + 1}">下一页</a>
            </c:if>
        </div>
    </div>
</body>
</html>
