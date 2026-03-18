package com.linda.dao;


import com.linda.entity.Article;
import com.linda.entity.PageBean;
import com.linda.util.DBUtil;
import java.sql.*;
        import java.util.ArrayList;
import java.util.List;
/**
 * @author: Linda
 * @date: 2026/3/15 13:48
 * @description:
 */
public class ArticleDAO {

    // 发布文章
    public boolean addArticle(Article article) {
        String sql = "INSERT INTO article (title, content, user_id) VALUES (?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, article.getTitle());
            pstmt.setString(2, article.getContent());
            pstmt.setInt(3, article.getUserId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 获取文章分页列表
    public PageBean<Article> getArticlesByPage(int currentPage, int pageSize) {
        PageBean<Article> pageBean = new PageBean<>();
        pageBean.setCurrentPage(currentPage);
        pageBean.setPageSize(pageSize);

        String countSql = "SELECT COUNT(*) FROM article";
        String dataSql = "SELECT a.*, u.username, " +
                "(SELECT COUNT(*) FROM comment WHERE article_id = a.id) as commentCount " +
                "FROM article a " +
                "LEFT JOIN user u ON a.user_id = u.id " +
                "ORDER BY a.created_time DESC " +
                "LIMIT ?, ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement countStmt = conn.prepareStatement(countSql);
             PreparedStatement dataStmt = conn.prepareStatement(dataSql)) {

            // 获取总记录数
            ResultSet countRs = countStmt.executeQuery();
            if (countRs.next()) {
                pageBean.setTotalCount(countRs.getInt(1));
            }

            // 获取当前页数据
            int offset = (currentPage - 1) * pageSize;
            dataStmt.setInt(1, offset);
            dataStmt.setInt(2, pageSize);

            ResultSet dataRs = dataStmt.executeQuery();
            List<Article> articles = new ArrayList<>();
            while (dataRs.next()) {
                Article article = new Article();
                article.setId(dataRs.getInt("id"));
                article.setTitle(dataRs.getString("title"));
                article.setContent(dataRs.getString("content"));
                article.setUserId(dataRs.getInt("user_id"));
                article.setUsername(dataRs.getString("username"));
                article.setCreatedTime(dataRs.getTimestamp("created_time"));
                article.setUpdatedTime(dataRs.getTimestamp("updated_time"));
                article.setCommentCount(dataRs.getInt("commentCount"));
                articles.add(article);
            }
            pageBean.setData(articles);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return pageBean;
    }

    // 根据ID获取文章
    public Article getArticleById(int id) {
        String sql = "SELECT a.*, u.username FROM article a " +
                "LEFT JOIN user u ON a.user_id = u.id " +
                "WHERE a.id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Article article = new Article();
                article.setId(rs.getInt("id"));
                article.setTitle(rs.getString("title"));
                article.setContent(rs.getString("content"));
                article.setUserId(rs.getInt("user_id"));
                article.setUsername(rs.getString("username"));
                article.setCreatedTime(rs.getTimestamp("created_time"));
                article.setUpdatedTime(rs.getTimestamp("updated_time"));
                return article;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}

