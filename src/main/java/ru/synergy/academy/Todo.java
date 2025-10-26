package ru.synergy.academy;

public class Todo {
    private int id;
    private String title;
    private boolean completed;
    private int userId;

    public Todo() {}
    public Todo(String title, boolean completed) {
        this.title = title;
        this.completed = completed;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    @Override
    public String toString() {
        return "Todo{id=" + id + ", title='" + title + "', completed=" + completed + '}';
    }
}