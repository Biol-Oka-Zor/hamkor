package com.example.hamkor.model;

public class Profile {

    private Long id;
    private String profileName;
    private String profileEmail;
    private String profileTel;
    private String profileCity;
    private String profileAbout;

    public Profile() {
    }

    public Profile(Long id, String profileName, String profileEmail, String profileTel, String profileCity, String profileAbout) {
        this.id = id;
        this.profileName = profileName;
        this.profileEmail = profileEmail;
        this.profileTel = profileTel;
        this.profileCity = profileCity;
        this.profileAbout = profileAbout;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProfileName() {
        return profileName;
    }

    public void setProfileName(String profileName) {
        this.profileName = profileName;
    }

    public String getProfileEmail() {
        return profileEmail;
    }

    public void setProfileEmail(String profileEmail) {
        this.profileEmail = profileEmail;
    }

    public String getProfileTel() {
        return profileTel;
    }

    public void setProfileTel(String profileTel) {
        this.profileTel = profileTel;
    }

    public String getProfileCity() {
        return profileCity;
    }

    public void setProfileCity(String profileCity) {
        this.profileCity = profileCity;
    }

    public String getProfileAbout() {
        return profileAbout;
    }

    public void setProfileAbout(String profileAbout) {
        this.profileAbout = profileAbout;
    }
}
