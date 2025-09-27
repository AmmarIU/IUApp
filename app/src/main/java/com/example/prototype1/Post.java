package com.example.prototype1;
public class Post {
    private String username;
    private String content;
    private long timestamp;

    public Post() {} // Firebase needs empty constructor

    public Post(String username, String content, long timestamp) {
        this.username = username;
        this.content = content;
        this.timestamp = timestamp;
    }

    public String getUsername() { return username; }
    public String getContent() { return content; }
    public long getTimestamp() { return timestamp; }
}
