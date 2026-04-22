package com.example.hamkor.repository;

import com.example.hamkor.dto.ProductDto;
import com.example.hamkor.model.Product;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepositoryImpl implements ProductRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Product> rowMapper = (rs, rowNum) -> new Product(
            rs.getLong("id"),
            rs.getString("product_title"),
            rs.getBigDecimal("product_price"),
            rs.getString("product_coin"),
            rs.getString("product_outor"),
            rs.getString("product_category")
    );

    public ProductRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Product> findAll() {
        return jdbcTemplate.query("select * from product order by id", rowMapper);
    }

    @Override
    public Optional<Product> findById(Long id) {
        List<Product> result = jdbcTemplate.query("select * from product where id = ?", rowMapper, id);
        return result.stream().findFirst();
    }

    @Override
    public int save(ProductDto dto) {
        return jdbcTemplate.update("""
                insert into product (product_title, product_price, product_coin, product_outor, product_category)
                values (?, ?, ?, ?, ?)
                """, dto.getProductTitle(), dto.getProductPrice(), dto.getProductCoin(), dto.getProductOutor(), dto.getProductCategory());
    }

    @Override
    public int update(Long id, ProductDto dto) {
        return jdbcTemplate.update("""
                update product
                set product_title = ?, product_price = ?, product_coin = ?, product_outor = ?, product_category = ?
                where id = ?
                """, dto.getProductTitle(), dto.getProductPrice(), dto.getProductCoin(), dto.getProductOutor(), dto.getProductCategory(), id);
    }

    @Override
    public int delete(Long id) {
        return jdbcTemplate.update("delete from product where id = ?", id);
    }
}
