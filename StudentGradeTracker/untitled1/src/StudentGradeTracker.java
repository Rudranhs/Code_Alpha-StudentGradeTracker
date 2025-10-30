import java.io.*;
import java.util.*;

public class StudentGradeTracker {

    private static final String FILE_NAME = "grades.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> grades = new ArrayList<>();
        ArrayList<String> students = new ArrayList<>();

        // Load saved data from file (if exists)
        loadData(students, grades);

        while (true) {
            System.out.println("\n--- Student Grade Tracker ---");
            System.out.println("1. Add Student & Grade");
            System.out.println("2. View All Students");
            System.out.println("3. Show Report");
            System.out.println("4. Save & Exit");
            System.out.print("Choose option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter grade (0-100): ");
                    int grade;
                    try {
                        grade = Integer.parseInt(sc.nextLine());
                        if (grade < 0 || grade > 100) {
                            System.out.println("Grade must be between 0 and 100.");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid grade! Enter a number.");
                        break;
                    }

                    students.add(name);
                    grades.add(grade);
                    System.out.println("✅ Added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students added yet.");
                    } else {
                        System.out.println("\n--- Student List ---");
                        for (int i = 0; i < students.size(); i++) {
                            System.out.println(students.get(i) + " - " + grades.get(i));
                        }
                    }
                    break;

                case 3:
                    if (grades.isEmpty()) {
                        System.out.println("No data available!");
                    } else {
                        int sum = 0, max = grades.get(0), min = grades.get(0);
                        for (int g : grades) {
                            sum += g;
                            if (g > max) max = g;
                            if (g < min) min = g;
                        }
                        double avg = (double) sum / grades.size();
                        System.out.println("\n--- Report ---");
                        System.out.println("Total Students: " + students.size());
                        System.out.println("Average: " + avg);
                        System.out.println("Highest: " + max);
                        System.out.println("Lowest: " + min);
                    }
                    break;

                case 4:
                    saveData(students, grades);
                    System.out.println("Data saved! Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please select between 1-4.");
            }
        }
    }

    // Save data to file
    private static void saveData(ArrayList<String> students, ArrayList<Integer> grades) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < students.size(); i++) {
                pw.println(students.get(i) + "," + grades.get(i));
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load data from file
    private static void loadData(ArrayList<String> students, ArrayList<Integer> grades) {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String[] parts = fileScanner.nextLine().split(",");
                if (parts.length == 2) {
                    students.add(parts[0]);
                    grades.add(Integer.parseInt(parts[1]));
                }
            }
            System.out.println("📂 Previous data loaded.");
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
