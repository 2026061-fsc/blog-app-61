package com.example.blog_app;

import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.simple.JdbcClient;
import java.util.List;
import java.util.Optional;

@Repository
public class BlogRepository {
    private final JdbcClient jdbcClient;

    public BlogRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public void save(String title, String hon) {
        jdbcClient.sql("INSERT INTO users (name, description) VALUES (:title, :hon)")
                .param("title", title)
                .param("hon", hon)
                .update();
    }

    public List<Blog> findAll() {
        return jdbcClient.sql("SELECT id, name, description FROM users") 
                .query(Blog.class)
                .list();
    }

    public Optional<Blog> findById(Integer id) {
        return jdbcClient.sql("SELECT id, name, description FROM users WHERE id = :id") 
                .param("id", id)
                .query(Blog.class)
                .optional();
    }

    public void deleteById(Integer id) {
        jdbcClient.sql("DELETE FROM users WHERE id = :id")
                .param("id", id)
                .update();
    }
}