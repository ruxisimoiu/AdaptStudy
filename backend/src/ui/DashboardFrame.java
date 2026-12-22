package ui;

import model.StudyPlan;
import model.User;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.Map;

public class DashboardFrame extends JFrame {
    private final User currentUser;
    private final Map<String, User> users;
    private long nextPlanId = 1;

    private final DefaultListModel<String> plansListModel;
    private final JList<String> plansList;
    private final JTextField planTitleField;
    private final JTextField totalDaysField;
    private final JTextField dailyMinutesField;
    private final JLabel statusLabel;

    public DashboardFrame(User currentUser, Map<String, User> users) {
        this.currentUser = currentUser;
        this.users = users;

        Color bgColor = new Color(252, 245, 250);       // fundal roz-alb pal
        Color primaryColor = new Color(147, 51, 234);   // mov pentru bara de sus si buton
        Color accentColor = new Color(236, 72, 153);    // roz pentru accent
        Color borderColor = new Color(233, 213, 255);   // bordura lavanda
        Color textColor = new Color(59, 7, 100);        // mov inchis pentru text
        setTitle("AdaptStudy - Dashboard");
        setSize(620, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel rootPanel = new JPanel(new BorderLayout(15, 15));
        rootPanel.setBackground(bgColor);
        rootPanel.setBorder(new EmptyBorder(0, 0, 15, 0));

        // Bara de sus
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(primaryColor);
        topBar.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel welcomeLabel = new JLabel("AdaptStudy  |  Bine ai venit, " + currentUser.getUsername());
        welcomeLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        welcomeLabel.setForeground(Color.WHITE);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(Color.WHITE);
        logoutButton.setForeground(primaryColor);
        logoutButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        logoutButton.setFocusPainted(false);
        logoutButton.setBorder(new EmptyBorder(6, 14, 6, 14));
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        topBar.add(welcomeLabel, BorderLayout.WEST);
        topBar.add(logoutButton, BorderLayout.EAST);

        // Continut central cu margini
        JPanel contentPanel = new JPanel(new BorderLayout(15, 15));
        contentPanel.setBackground(bgColor);
        contentPanel.setBorder(new EmptyBorder(0, 20, 0, 20));

        // Sectiunea de lista planuri
        JPanel listCard = new JPanel(new BorderLayout(8, 8));
        listCard.setBackground(Color.WHITE);
        listCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(229, 231, 235), 1),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel listTitle = new JLabel("Planurile tale de studiu");
        listTitle.setFont(new Font("SansSerif", Font.BOLD, 14));
        listTitle.setForeground(textColor);

        plansListModel = new DefaultListModel<>();
        plansList = new JList<>(plansListModel);
        plansList.setFont(new Font("SansSerif", Font.PLAIN, 13));
        plansList.setFixedCellHeight(30);
        JScrollPane scrollPane = new JScrollPane(plansList);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(229, 231, 235), 1));
        refreshPlansList();

        listCard.add(listTitle, BorderLayout.NORTH);
        listCard.add(scrollPane, BorderLayout.CENTER);

        // Card jos pentru creare plan nou
        JPanel formCard = new JPanel(new BorderLayout(10, 10));
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(229, 231, 235), 1),
                new EmptyBorder(15, 15, 15, 15)
        ));

        JLabel formTitle = new JLabel("Adauga un Study Plan nou");
        formTitle.setFont(new Font("SansSerif", Font.BOLD, 14));
        formTitle.setForeground(textColor);

        JPanel fieldsPanel = new JPanel(new GridLayout(3, 2, 10, 8));
        fieldsPanel.setBackground(Color.WHITE);

        planTitleField = createStyledField();
        totalDaysField = createStyledField();
        dailyMinutesField = createStyledField();

        fieldsPanel.add(new JLabel("Titlu plan:"));
        fieldsPanel.add(planTitleField);
        fieldsPanel.add(new JLabel("Numar zile:"));
        fieldsPanel.add(totalDaysField);
        fieldsPanel.add(new JLabel("Minute pe zi:"));
        fieldsPanel.add(dailyMinutesField);

        JPanel formBottom = new JPanel(new BorderLayout(10, 0));
        formBottom.setBackground(Color.WHITE);

        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(107, 114, 128));

        JButton createPlanButton = new JButton("Creeaza Plan");
        createPlanButton.setBackground(primaryColor);
        createPlanButton.setForeground(Color.WHITE);
        createPlanButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        createPlanButton.setFocusPainted(false);
        createPlanButton.setBorder(new EmptyBorder(8, 18, 8, 18));
        createPlanButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        formBottom.add(statusLabel, BorderLayout.CENTER);
        formBottom.add(createPlanButton, BorderLayout.EAST);

        formCard.add(formTitle, BorderLayout.NORTH);
        formCard.add(fieldsPanel, BorderLayout.CENTER);
        formCard.add(formBottom, BorderLayout.SOUTH);

        contentPanel.add(listCard, BorderLayout.CENTER);
        contentPanel.add(formCard, BorderLayout.SOUTH);

        rootPanel.add(topBar, BorderLayout.NORTH);
        rootPanel.add(contentPanel, BorderLayout.CENTER);

        setContentPane(rootPanel);

        createPlanButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleCreatePlan();
            }
        });

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LoginFrame loginFrame = new LoginFrame(users);
                loginFrame.setVisible(true);
                dispose();
            }
        });
    }

    private JTextField createStyledField() {
        JTextField field = new JTextField();
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(209, 213, 219), 1),
                new EmptyBorder(5, 8, 5, 8)
        ));
        return field;
    }

    private void handleCreatePlan() {
        String title = planTitleField.getText().trim();
        String daysText = totalDaysField.getText().trim();
        String minutesText = dailyMinutesField.getText().trim();

        if (title.isEmpty() || daysText.isEmpty() || minutesText.isEmpty()) {
            statusLabel.setText("Completeaza toate campurile.");
            return;
        }

        try {
            int totalDays = Integer.parseInt(daysText);
            int dailyMinutes = Integer.parseInt(minutesText);

            if (totalDays <= 0 || dailyMinutes <= 0) {
                statusLabel.setText("Zilele si minutele trebuie sa fie pozitive.");
                return;
            }

            StudyPlan plan = new StudyPlan(nextPlanId++, title, totalDays, dailyMinutes, LocalDate.now(), currentUser);
            currentUser.addStudyPlan(plan);

            planTitleField.setText("");
            totalDaysField.setText("");
            dailyMinutesField.setText("");
            statusLabel.setText("Plan creat: " + title);

            refreshPlansList();
        } catch (NumberFormatException ex) {
            statusLabel.setText("Zilele si minutele trebuie sa fie numere intregi.");
        }
    }

    private void refreshPlansList() {
        plansListModel.clear();
        for (StudyPlan plan : currentUser.getStudyPlans()) {
            String item = "  " + plan.getTitle() + "  —  " + plan.getTotalDays() + " zile  |  " + plan.getDailyMinutes() + " min/zi";
            plansListModel.addElement(item);
        }
    }
}