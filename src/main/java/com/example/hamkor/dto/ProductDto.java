package com.example.hamkor.dto;

import java.math.BigDecimal;

public class ProductDto {

    private String productTitle;
    private BigDecimal productPrice;
    private String productCoin;
    private String productOutor;
    private String productCategory;

    public ProductDto() {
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
