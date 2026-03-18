package com.linda.dao;

import com.linda.entity.Comment;
import com.linda.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 * @author: Linda
 * @date: 2026/3/15 13:49
 * @description:
 */
public class CommentDAO {

    // 添加评论
    public boolean addComment(Comment comment) {
        String sql = "INSERT INTO comment (content, user_id, article_id) VALUES (?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, comment.getContent());
            pstmt.setInt(2, comment.getUserId());
            pstmt.setInt(3, comment.getArticleId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 获取文章的所有评论
    public List<Comment> getCommentsByArticleId(int articleId) {
        String sql = "SELECT c.*, u.username FROM comment c " +
                "LEFT JOIN user u ON c.user_id = u.id " +
                "WHERE c.article_id = ? " +
                "ORDER BY c.created_time DESC";

        List<Comment> comments = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, articleId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Comment comment = new Comment();
                comment.setId(rs.getInt("id"));
                comment.setContent(rs.getString("content"));
                comment.setUserId(rs.getInt("user_id"));
                comment.setUsername(rs.getString("username"));
                comment.setArticleId(rs.getInt("article_id"));
                comment.setCreatedTime(rs.getTimestamp("created_time"));
                comments.add(comment);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return comments;
    }
}

