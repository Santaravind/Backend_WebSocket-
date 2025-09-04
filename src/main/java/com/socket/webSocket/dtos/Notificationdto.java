package com.socket.webSocket.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Notificationdto {

    private String title;
    private String message;
    private String link;

    public Notificationdto(String title, String message, String link) {
        this.title = title;
        this.message = message;
        this.link = link;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }
}
