package com.example.hamkor.model;

public class UserBuyer {

    private Long id;
    private String userName;
    private String userEmail;
    private String userTel;
    private String userCity;
    private String userWork;

    public UserBuyer() {
    }

    public UserBuyer(Long id, String userName, String userEmail, String userTel, String userCity, String userWork) {
        this.id = id;
        this.userName = userName;
        this.userEmail = userEmail;
        this.userTel = userTel;
        this.userCity = userCity;
        this.userWork = userWork;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserTel() {
        return userTel;
    }

    public void setUserTel(String userTel) {
        this.userTel = userTel;
    }

    public String getUserCity() {
        return userCity;
    }

    public void setUserCity(String userCity) {
        this.userCity = userCity;
    }

    public String getUserWork() {
        return userWork;
    }

    public void setUserWork(String userWork) {
        this.userWork = userWork;
    }
}
