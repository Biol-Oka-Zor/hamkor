package com.example.hamkor.model;

import java.time.LocalDateTime;

public class Coment {

    private Long id;
    private String comentAuthor;
    private String comentText;
    private LocalDateTime comentTime;

    public Coment() {
    }

    public Coment(Long id, String comentAuthor, String comentText, LocalDateTime comentTime) {
        this.id = id;
        this.comentAuthor = comentAuthor;
        this.comentText = comentText;
        this.comentTime = comentTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getComentAuthor() {
        return comentAuthor;
    }

    public void setComentAuthor(String comentAuthor) {
        this.comentAuthor = comentAuthor;
    }

    public String getComentText() {
        return comentText;
    }

    public void setComentText(String comentText) {
        this.comentText = comentText;
    }

    public LocalDateTime getComentTime() {
        return comentTime;
    }

    public void setComentTime(LocalDateTime comentTime) {
        this.comentTime = comentTime;
    }
}
