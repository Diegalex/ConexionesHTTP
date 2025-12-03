package com.example.conexioneshttp.posts;

public class Post {
    private int userId;
    private int id;
    private String title;
    private String body;


    public Post(int userId, int id, String title, String body) {
        this.id = id;
        this.title = title;
        this.body = body;
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getBody() {
        return body;
    }
    public void setBody(String body) {
        this.body = body;
    }
}
