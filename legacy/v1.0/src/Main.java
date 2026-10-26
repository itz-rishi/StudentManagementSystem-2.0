import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    // Method to save student data into file
    static void saveToFile(ArrayList<Student> students) {

        try {

            FileWriter writer = new FileWriter("students.txt");

            for (Student s : students) {

                writer.write(
                        "ID: " + s.id +
                                ", Name: " + s.name +
                                ", Age: " + s.age +
                                "\n"
                );
            }

            writer.close();

            System.out.println("Data saved to file successfully!");

        } catch (IOException e) {

            System.out.println("Error saving file.");
        }
    }

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    students.add(new Student(id, name, age));

                    System.out.println("Student Added Successfully!");

                    saveToFile(students);

                    break;

                case 2:

                    if (students.isEmpty()) {

                        System.out.println("No students found.");

                    } else {

                        System.out.println("\n===== Student List =====");

                        for (Student s : students) {
                            s.display();
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < students.size(); i++) {

                        if (students.get(i).id == deleteId) {

                            students.remove(i);

                            found = true;

                            System.out.println("Student Deleted Successfully!");

                            saveToFile(students);

                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Student ID to Search: ");
                    int searchId = sc.nextInt();

                    boolean studentFound = false;

                    for (Student s : students) {

                        if (s.id == searchId) {

                            System.out.println("\nStudent Found:");
                            s.display();

                            studentFound = true;
                            break;
                        }
                    }

                    if (!studentFound) {
                        System.out.println("Student not found.");
                    }

                    break;

                case 5:

                    System.out.println("Exiting Program...");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}