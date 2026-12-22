package model;

import java.time.LocalDate;

public class Flashcard {
    private Long id;
    private String question;
    private String answer;
    private int box; // 1 = trebuie repetat des
    private LocalDate nextReviewDate;
    private Chapter chapter;

    public Flashcard(Long id, String question, String answer, Chapter chapter) {
        this.id = id;
        this.question = question;
        this.answer = answer;
        this.box = 1;
        this.nextReviewDate = LocalDate.now();
        this.chapter = chapter;
    }

    public Long getId() { return id; }
    public String getQuestion() { return question; }
    public String getAnswer() { return answer; }
    public int getBox() { return box; }
    public void setBox(int box) { this.box = box; }
    public LocalDate getNextReviewDate() { return nextReviewDate; }
    public void setNextReviewDate(LocalDate nextReviewDate) { this.nextReviewDate = nextReviewDate; }
    public Chapter getChapter() { return chapter; }
}