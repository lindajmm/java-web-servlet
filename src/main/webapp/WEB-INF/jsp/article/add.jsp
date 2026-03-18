<%-- /WEB-INF/jsp/article/add.jsp --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.linda.entity.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>发布文章 - 博客系统</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f5f5f5; }
        .container { max-width: 800px; margin: 0 auto; }
        .header { background: white; padding: 20px; border-radius: 5px; margin-bottom: 20px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); display: flex; justify-content: space-between; align-items: center; }
        .header h1 { margin: 0; color: #333; }
        .nav a { margin-left: 15px; color: #007bff; text-decoration: none; }
        .nav a:hover { text-decoration: underline; }
        .form-container { background: white; padding: 30px; border-radius: 5px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        h2 { margin-top: 0; color: #333; }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 5px; color: #666; }
        input[type="text"], textarea { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; font-size: 16px; }
        textarea { height: 300px; resize: vertical; }
        button { padding: 12px 30px; background: #007bff; color: white; border: none; border-radius: 4px; cursor: pointer; font-size: 16px; }
        button:hover { background: #0056b3; }
        .cancel { margin-left: 10px; padding: 12px 30px; background: #6c757d; color: white; text-decoration: none; border-radius: 4px; }
        .cancel:hover { background: #545b62; }
        .error { color: red; margin-bottom: 20px; }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>发布新文章</h1>
            <div class="nav">
                <span>欢迎，<%= ((User)session.getAttribute("user")).getUsername() %></span>
                <a href="${pageContext.request.contextPath}/article/list">返回首页</a>
                <a href="${pageContext.request.contextPath}/logout">退出</a>
            </div>
        </div>

        <div class="form-container">
            <% if (request.getAttribute("error") != null) { %>
                <div class="error"><%= request.getAttribute("error") %></div>
            <% } %>

            <form method="post" action="${pageContext.request.contextPath}/article/add">
                <div class="form-group">
                    <label>标题：</label>
                    <input type="text" name="title" required>
                </div>
                <div class="form-group">
                    <label>内容：</label>
                    <textarea name="content" required></textarea>
                </div>
                <div>
                    <button type="submit">发布文章</button>
                    <a href="${pageContext.request.contextPath}/article/list" class="cancel">取消</a>
                </div>
            </form>
        </div>
    </div>
</body>
</html>