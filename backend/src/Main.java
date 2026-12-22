import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.io.File;

import model.Chapter;
import model.Difficulty;
import model.StudyPlan;
import model.Subject;
import model.User;
import service.StudyPlanService;

public class Main {
    private static final Map<String, User> users = new HashMap<>();
    private static long nextId = 1;
    private static final StudyPlanService studyPlanService = new StudyPlanService();

    public static void main(String[] args) {
        File inputFolder = new File("input");
        File outputFolder = new File("output");

        if (!outputFolder.exists()) {
            outputFolder.mkdirs();
        }

        File[] inputFiles = inputFolder.listFiles();
        if (inputFiles == null || inputFiles.length == 0) {
            System.out.println("Nu exista fisiere in folderul input.");
            return;
        }

        for (File inputFile : inputFiles) {
            if (inputFile.isFile() && inputFile.getName().endsWith(".txt")) {
                String outputFileName = "out_" + inputFile.getName();
                String outputPath = new File(outputFolder, outputFileName).getPath();

                // Daca vrei ca fiecare test sa fie complet independent, golesti map-ul de useri:
                users.clear();
                nextId = 1;

                runFromFile(inputFile.getPath(), outputPath);
            }
        }
    }

    private static void runFromFile(String inputPath, String outputPath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(inputPath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {

            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] parts = line.split("\\s+");
                if (parts.length < 3) {
                    writeLine(writer, "Linie invalida: " + line);
                    continue;
                }

                String username = parts[0];
                String password = parts[1];
                String action = parts[2];

                User user = authenticateOrCreate(username, password, writer);
                if (user == null) {
                    continue;
                }

                if (action.equals("CREATE_PLAN")) {
                    String planTitle = parts[3];
                    int totalDays = Integer.parseInt(parts[4]);
                    int dailyMinutes = Integer.parseInt(parts[5]);

                    StudyPlan plan = new StudyPlan(nextId++, planTitle, totalDays, dailyMinutes, LocalDate.now(), user);
                    user.addStudyPlan(plan);
                    writeLine(writer, "Plan creat: " + planTitle + " pentru " + username);

                } else if (action.equals("ADD_SUBJECT")) {
                    String planTitle = parts[3];
                    String subjectName = parts[4];

                    StudyPlan plan = findPlanByTitle(user, planTitle);
                    if (plan == null) {
                        writeLine(writer, "Plan inexistent: " + planTitle);
                        continue;
                    }

                    Subject subject = new Subject(nextId++, subjectName, plan);
                    plan.addSubject(subject);
                    writeLine(writer, "Materie adaugata: " + subjectName + " in " + planTitle);

                } else if (action.equals("ADD_CHAPTER")) {
                    String planTitle = parts[3];
                    String subjectName = parts[4];
                    String chapterName = parts[5];
                    Difficulty difficulty = Difficulty.valueOf(parts[6]);

                    StudyPlan plan = findPlanByTitle(user, planTitle);
                    if (plan == null) {
                        writeLine(writer, "Plan inexistent: " + planTitle);
                        continue;
                    }

                    Subject subject = findSubjectByName(plan, subjectName);
                    if (subject == null) {
                        writeLine(writer, "Materie inexistenta: " + subjectName);
                        continue;
                    }

                    Chapter chapter = new Chapter(nextId++, chapterName, difficulty, subject);
                    subject.addChapter(chapter);
                    writeLine(writer, "Capitol adaugat: " + chapterName + " (" + difficulty + ") la " + subjectName);

                } else if (action.equals("UPDATE_PROGRESS")) {
                    String planTitle = parts[3];
                    String subjectName = parts[4];
                    String chapterName = parts[5];
                    int newProgress = Integer.parseInt(parts[6]);

                    StudyPlan plan = findPlanByTitle(user, planTitle);
                    if (plan == null) {
                        writeLine(writer, "Plan inexistent: " + planTitle);
                        continue;
                    }

                    Subject subject = findSubjectByName(plan, subjectName);
                    if (subject == null) {
                        writeLine(writer, "Materie inexistenta: " + subjectName);
                        continue;
                    }

                    Chapter chapter = findChapterByName(subject, chapterName);
                    if (chapter == null) {
                        writeLine(writer, "Capitol inexistent: " + chapterName);
                        continue;
                    }

                    chapter.updateProgress(newProgress);
                    writeLine(writer, "Progres actualizat: " + chapterName + " -> " + chapter.getProgress() + "%");

                } else if (action.equals("SHOW_PLAN")) {
                    String planTitle = parts[3];
                    int currentDay = Integer.parseInt(parts[4]);

                    StudyPlan plan = findPlanByTitle(user, planTitle);
                    if (plan == null) {
                        writeLine(writer, "Plan inexistent: " + planTitle);
                        continue;
                    }

                    studyPlanService.printDailyPlan(plan, currentDay, writer);

                } else {
                    writeLine(writer, "Actiune necunoscuta: " + action);
                }
            }

            System.out.println("Gata! Rezultatul a fost scris in " + outputPath);
        } catch (IOException e) {
            System.out.println("Eroare la citirea/scrierea fisierelor: " + e.getMessage());
        }
    }

    private static void writeLine(BufferedWriter writer, String text) throws IOException {
        writer.write(text);
        writer.newLine();
    }

    private static User authenticateOrCreate(String username, String password, BufferedWriter writer) throws IOException {
        if (users.containsKey(username)) {
            User existingUser = users.get(username);
            if (existingUser.getPasswordHash().equals(password)) {
                return existingUser;
            } else {
                writeLine(writer, "EROARE: Parola gresita pentru userul " + username);
                return null;
            }
        } else {
            User newUser = new User(nextId++, username, username + "@example.com", password);
            users.put(username, newUser);
            writeLine(writer, "model.User nou creat: " + username);
            return newUser;
        }
    }

    private static StudyPlan findPlanByTitle(User user, String title) {
        for (StudyPlan plan : user.getStudyPlans()) {
            if (plan.getTitle().equals(title)) {
                return plan;
            }
        }
        return null;
    }

    private static Subject findSubjectByName(StudyPlan plan, String name) {
        for (Subject subject : plan.getSubjects()) {
            if (subject.getName().equals(name)) {
                return subject;
            }
        }
        return null;
    }

    private static Chapter findChapterByName(Subject subject, String name) {
        for (Chapter chapter : subject.getChapters()) {
            if (chapter.getName().equals(name)) {
                return chapter;
            }
        }
        return null;
    }
}