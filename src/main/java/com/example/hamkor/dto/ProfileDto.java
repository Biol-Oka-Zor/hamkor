package com.example.hamkor.dto;

public class ProfileDto {

    private String profileName;
    private String profileEmail;
    private String profileTel;
    private String profileCity;
    private String profileAbout;

    public ProfileDto() {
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
