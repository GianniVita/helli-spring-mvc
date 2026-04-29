package org.lessons.java.spring.hello_spring_mvc.model;

public class Appointment {
    private static int idCounter = 1;
    private int id;
    private String title;
    private String description;
    private String date;

    public Appointment() {
        this.id = idCounter++;
    }

    public Appointment(String title, String description, String date) {
        this.id = idCounter++;
        this.title = title;
        this.description = description;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
