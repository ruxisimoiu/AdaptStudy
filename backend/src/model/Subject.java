package model;

import java.util.ArrayList;
import java.util.List;

public class Subject {
    private Long id;
    private String name;
    private StudyPlan studyPlan;
    private List<Chapter> chapters;

    public Subject(Long id, String name, StudyPlan studyPlan) {
        this.id = id;
        this.name = name;
        this.studyPlan = studyPlan;
        this.chapters = new ArrayList<>();
    }

    public void addChapter(Chapter chapter) {
        chapters.add(chapter);
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public StudyPlan getStudyPlan() { return studyPlan; }
    public List<Chapter> getChapters() { return chapters; }
}