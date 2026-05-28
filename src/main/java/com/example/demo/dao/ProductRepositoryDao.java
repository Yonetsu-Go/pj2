package com.example.demo.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.ProductEntity;

@Repository
public class ProductRepositoryDao {

    private final JdbcTemplate jdbcTemplate;

    public ProductRepositoryDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ProductEntity> searchDb() {

        String sql = "SELECT * FROM product";

        List<Map<String, Object>> results = jdbcTemplate.queryForList(sql);
        List<ProductEntity> list = new ArrayList<>();

        for (Map<String, Object> row : results) {

            ProductEntity p = new ProductEntity();

            p.setId((int) row.get("id"));
            p.setName((String) row.get("name"));

            list.add(p);
        }

        return list;
    }
}

