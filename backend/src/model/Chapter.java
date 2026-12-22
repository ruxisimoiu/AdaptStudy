package model;

import java.util.ArrayList;
import java.util.List;

public class Chapter {
    private Long id;
    private String name;
    private Difficulty difficulty;
    private int progress; // 0 - 100
    private Subject subject;
    private List<Flashcard> flashcards;

    public Chapter(Long id, String name, Difficulty difficulty, Subject subject) {
        this.id = id;
        this.name = name;
        this.difficulty = difficulty;
        this.progress = 0;
        this.subject = subject;
        this.flashcards = new ArrayList<>();
    }

    public void updateProgress(int newProgress) {
        if (newProgress < 0) {
            this.progress = 0;
        } else if (newProgress > 100) {
            this.progress = 100;
        } else {
            this.progress = newProgress;
        }
    }

    public void addFlashcard(Flashcard flashcard) {
        flashcards.add(flashcard);
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Difficulty getDifficulty() { return difficulty; }
    public int getProgress() { return progress; }
    public Subject getSubject() { return subject; }
    public List<Flashcard> getFlashcards() { return flashcards; }
}