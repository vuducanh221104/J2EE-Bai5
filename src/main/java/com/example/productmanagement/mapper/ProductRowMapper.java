package com.example.productmanagement.mapper;

import com.example.productmanagement.model.Product;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * RowMapper for mapping SQL ResultSet to Product entity
 * Used with JdbcTemplate for manual SQL queries
 */
public class ProductRowMapper implements RowMapper<Product> {

    @Override
    public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
        Product product = new Product();
        product.setId(rs.getLong("id"));
        product.setCode(rs.getString("code"));
        product.setName(rs.getString("name"));
        product.setPrice(rs.getDouble("price"));
        product.setImage(rs.getString("image"));
        product.setCategory(rs.getString("category"));
        return product;
    }
}
