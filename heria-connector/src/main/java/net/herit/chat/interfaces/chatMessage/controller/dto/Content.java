package net.herit.chat.interfaces.chatMessage.controller.dto;

public class Content {
    private String content;

    private Content(String content) {
        this.content = content;
    }

    public static Content create(String content){
        return new Content(content);
    }

    public String getContent() {
        return content;
    }
}
