package com.example.hamkor.repository;

import com.example.hamkor.dto.CartDto;
import com.example.hamkor.model.Cart;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CartRepositoryImpl implements CartRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Cart> rowMapper = (rs, rowNum) -> new Cart(
            rs.getLong("id"),
            rs.getString("cart_title"),
            rs.getString("cart_customer"),
            rs.getInt("cart_count"),
            rs.getBigDecimal("cart_price")
    );

    public CartRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Cart> findAll() {
        return jdbcTemplate.query("select * from cart order by id", rowMapper);
    }

    @Override
    public Optional<Cart> findById(Long id) {
        List<Cart> result = jdbcTemplate.query("select * from cart where id = ?", rowMapper, id);
        return result.stream().findFirst();
    }

    @Override
    public int save(CartDto dto) {
        return jdbcTemplate.update("""
                insert into cart (cart_title, cart_customer, cart_count, cart_price)
                values (?, ?, ?, ?)
                """, dto.getCartTitle(), dto.getCartCustomer(), dto.getCartCount(), dto.getCartPrice());
    }

    @Override
    public int update(Long id, CartDto dto) {
        return jdbcTemplate.update("""
                update cart
                set cart_title = ?, cart_customer = ?, cart_count = ?, cart_price = ?
                where id = ?
                """, dto.getCartTitle(), dto.getCartCustomer(), dto.getCartCount(), dto.getCartPrice(), id);
    }

    @Override
    public int delete(Long id) {
        return jdbcTemplate.update("delete from cart where id = ?", id);
    }
}
