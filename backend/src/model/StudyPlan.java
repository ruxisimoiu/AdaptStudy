package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudyPlan {
    private Long id;
    private String title;
    private int totalDays;
    private int dailyMinutes;
    private LocalDate startDate;
    private User user;
    private List<Subject> subjects;

    public StudyPlan(Long id, String title, int totalDays, int dailyMinutes, LocalDate startDate, User user) {
        this.id = id;
        this.title = title;
        this.totalDays = totalDays;
        this.dailyMinutes = dailyMinutes;
        this.startDate = startDate;
        this.user = user;
        this.subjects = new ArrayList<>();
    }

    public void addSubject(Subject subject) {
        subjects.add(subject);
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public int getTotalDays() { return totalDays; }
    public int getDailyMinutes() { return dailyMinutes; }
    public LocalDate getStartDate() { return startDate; }
    public User getUser() { return user; }
    public List<Subject> getSubjects() { return subjects; }
}