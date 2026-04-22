package com.example.hamkor.model;

import java.math.BigDecimal;

public class Cart {

    private Long id;
    private String cartTitle;
    private String cartCustomer;
    private Integer cartCount;
    private BigDecimal cartPrice;

    public Cart() {
    }

    public Cart(Long id, String cartTitle, String cartCustomer, Integer cartCount, BigDecimal cartPrice) {
        this.id = id;
        this.cartTitle = cartTitle;
        this.cartCustomer = cartCustomer;
        this.cartCount = cartCount;
        this.cartPrice = cartPrice;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCartTitle() {
        return cartTitle;
    }

    public void setCartTitle(String cartTitle) {
        this.cartTitle = cartTitle;
    }

    public String getCartCustomer() {
        return cartCustomer;
    }

    public void setCartCustomer(String cartCustomer) {
        this.cartCustomer = cartCustomer;
    }

    public Integer getCartCount() {
        return cartCount;
    }

    public void setCartCount(Integer cartCount) {
        this.cartCount = cartCount;
    }

    public BigDecimal getCartPrice() {
        return cartPrice;
    }

    public void setCartPrice(BigDecimal cartPrice) {
        this.cartPrice = cartPrice;
    }
}
