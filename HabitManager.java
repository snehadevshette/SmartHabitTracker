package smarthabit;

import java.io.*;
import java.util.*;

public class HabitManager {
    private List<Habit> habitList;

    public HabitManager() {
        habitList = new ArrayList<>();
    }

    public void addHabit(String name) {
        habitList.add(new Habit(name));
    }

    public List<Habit> getHabits() {
        return habitList;
    }

    public void incrementHabit(int index) {
        if (index >= 0 && index < habitList.size()) {
            habitList.get(index).increment();
        }
    }

    public void resetHabit(int index) {
        if (index >= 0 && index < habitList.size()) {
            habitList.get(index).reset();
        }
    }

    public void saveToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Habit h : habitList) {
                writer.println(h.getName() + "," + h.getCount());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadFromFile(String filename) {
        habitList.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                Habit habit = new Habit(parts[0]);
                for (int i = 0; i < Integer.parseInt(parts[1]); i++) {
                    habit.increment();
                }
                habitList.add(habit);
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }
}
