package service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import model.Chapter;
import model.StudyPlan;
import model.Subject;

public class StudyPlanService {

    public void printDailyPlan(StudyPlan plan, int currentDay, BufferedWriter writer) throws IOException {
        int daysLeft = plan.getTotalDays() - currentDay + 1;

        if (daysLeft <= 0) {
            writer.write("Planul '" + plan.getTitle() + "' s-a incheiat (ziua " + currentDay + " din " + plan.getTotalDays() + ").");
            writer.newLine();
            return;
        }

        List<Chapter> remainingChapters = new ArrayList<>();
        double totalRemainingEffort = 0.0;

        for (Subject subject : plan.getSubjects()) {
            for (Chapter chapter : subject.getChapters()) {
                if (chapter.getProgress() < 100) {
                    remainingChapters.add(chapter);
                    double remainingFraction = (100 - chapter.getProgress()) / 100.0;
                    double effort = remainingFraction * chapter.getDifficulty().getWeight();
                    totalRemainingEffort = totalRemainingEffort + effort;
                }
            }
        }

        writer.write("=== Plan: " + plan.getTitle() + " | Ziua " + currentDay + "/" + plan.getTotalDays()
                + " (zile ramase: " + daysLeft + ") | Buget azi: " + plan.getDailyMinutes() + " min ===");
        writer.newLine();

        if (remainingChapters.isEmpty()) {
            writer.write("Toate capitolele sunt finalizate! Poti trece la flashcard-uri pentru evaluare.");
            writer.newLine();
            return;
        }

        int dailyMinutes = plan.getDailyMinutes();

        for (Chapter chapter : remainingChapters) {
            double remainingFraction = (100 - chapter.getProgress()) / 100.0;
            double effort = remainingFraction * chapter.getDifficulty().getWeight();
            double share = effort / totalRemainingEffort;
            int allocatedMinutes = (int) Math.round(share * dailyMinutes);

            writer.write("  - [" + chapter.getSubject().getName() + "] "
                    + chapter.getName()
                    + " (" + chapter.getDifficulty() + ", progres: " + chapter.getProgress() + "%) -> "
                    + allocatedMinutes + " min azi");
            writer.newLine();
        }
    }
}