package com.example.hamkor.dto;

import java.math.BigDecimal;

public class CartDto {

    private String cartTitle;
    private String cartCustomer;
    private Integer cartCount;
    private BigDecimal cartPrice;

    public CartDto() {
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
