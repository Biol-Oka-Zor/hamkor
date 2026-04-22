package com.example.hamkor.dto;

import java.time.LocalDateTime;

public class ComentDto {

    private String comentAuthor;
    private String comentText;
    private LocalDateTime comentTime;

    public ComentDto() {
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
