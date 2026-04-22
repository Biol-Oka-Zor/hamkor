package com.example.hamkor.model;

import java.math.BigDecimal;

public class Product {

    private Long id;
    private String productTitle;
    private BigDecimal productPrice;
    private String productCoin;
    private String productOutor;
    private String productCategory;

    public Product() {
    }

    public Product(Long id, String productTitle, BigDecimal productPrice, String productCoin, String productOutor,
                   String productCategory) {
        this.id = id;
        this.productTitle = productTitle;
        this.productPrice = productPrice;
        this.productCoin = productCoin;
        this.productOutor = productOutor;
        this.productCategory = productCategory;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductTitle() {
        return productTitle;
    }

    public void setProductTitle(String productTitle) {
        this.productTitle = productTitle;
    }

    public BigDecimal getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(BigDecimal productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductCoin() {
        return productCoin;
    }

    public void setProductCoin(String productCoin) {
        this.productCoin = productCoin;
    }

    public String getProductOutor() {
        return productOutor;
    }

    public void setProductOutor(String productOutor) {
        this.productOutor = productOutor;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }
}
