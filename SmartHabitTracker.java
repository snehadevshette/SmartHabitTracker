package smarthabit;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class SmartHabitTracker extends JFrame {
    private HabitManager manager;
    private DefaultListModel<String> listModel;
    private JList<String> habitJList;
    private static final String FILE_NAME = "habits.txt";

    public SmartHabitTracker() {
        setTitle("📈 Smart Habit Tracker");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        manager = new HabitManager();
        manager.loadFromFile(FILE_NAME);

        listModel = new DefaultListModel<>();
        habitJList = new JList<>(listModel);
        refreshHabitList();

        JButton addButton = new JButton("➕ Add Habit");
        JButton incrementButton = new JButton("✅ Mark as Done");
        JButton resetButton = new JButton("🔁 Reset");
        JButton saveButton = new JButton("💾 Save Habits");

        addButton.addActionListener(e -> addHabit());
        incrementButton.addActionListener(e -> incrementHabit());
        resetButton.addActionListener(e -> resetHabit());
        saveButton.addActionListener(e -> saveHabits());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(incrementButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(saveButton);

        add(new JScrollPane(habitJList), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void addHabit() {
        String name = JOptionPane.showInputDialog(this, "Enter new habit name:");
        if (name != null && !name.trim().isEmpty()) {
            manager.addHabit(name.trim());
            refreshHabitList();
        }
    }

    private void incrementHabit() {
        int index = habitJList.getSelectedIndex();
        if (index != -1) {
            manager.incrementHabit(index);
            refreshHabitList();
        }
    }

    private void resetHabit() {
        int index = habitJList.getSelectedIndex();
        if (index != -1) {
            manager.resetHabit(index);
            refreshHabitList();
        }
    }

    private void saveHabits() {
        manager.saveToFile(FILE_NAME);
        JOptionPane.showMessageDialog(this, "Habits saved successfully!");
    }

    private void refreshHabitList() {
        listModel.clear();
        List<Habit> habits = manager.getHabits();
        for (Habit h : habits) {
            listModel.addElement(h.getName() + " ➜ Count: " + h.getCount());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SmartHabitTracker());
    }
}
