import java.util.*;

class Student {
    int id;
    String name;
    int[] marks;
    double average;
    int total;
    String grade;

    Student(int id, String name, int[] marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        calculateResult();
    }

    void calculateResult() {
        total = 0;

        for (int mark : marks) {
            total += mark;
        }

        average = (double) total / marks.length;

        if (average >= 90)
            grade = "A+";
        else if (average >= 80)
            grade = "A";
        else if (average >= 70)
            grade = "B";
        else if (average >= 60)
            grade = "C";
        else if (average >= 50)
            grade = "D";
        else
            grade = "F";
    }

    void display() {
        System.out.println("\nStudent ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Grade: " + grade);
    }
}

public class SchoolResultManagement {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Student s : students) {
            if (s.id == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int[] marks = new int[5];

        String[] subjects = {
            "English", "Maths", "Science", "Social Science", "Computer"
        };

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter " + subjects[i] + " marks (0-100): ");
            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks. Enter student details again.");
                return;
            }
        }

        students.add(new Student(id, name, marks));
        System.out.println("Student added successfully!");
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        students.sort((a, b) -> Integer.compare(b.total, a.total));

        System.out.println("\n========== STUDENT RANK LIST ==========");

        int rank = 1;

        for (Student s : students) {
            System.out.println("\nRank: " + rank++);
            s.display();
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                s.display();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    static void identifyDecliningStudents() {
        System.out.println("\nPerformance Decline Report");

        boolean found = false;

        for (Student s : students) {
            int firstHalf = (s.marks[0] + s.marks[1]) / 2;
            int secondHalf = (s.marks[3] + s.marks[4]) / 2;

            if (secondHalf < firstHalf) {
                System.out.println(
                    s.name + " - Performance needs attention."
                );
                found = true;
            }
        }

        if (!found) {
            System.out.println("No declining performance detected.");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== SCHOOL RESULT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Student Results and Ranks");
            System.out.println("3. Search Student");
            System.out.println("4. Identify Declining Performance");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                    
                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    identifyDecliningStudents();
                    break;

                case 5:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
