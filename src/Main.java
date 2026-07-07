import manager.StudentManager;
import model.Student;
import utils.FileManager;
import utils.InputValidator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager();

        // Load students from file
        manager.setStudents(FileManager.loadStudents());

        int choice;

        do {

            System.out.println("\n==========================================");
            System.out.println("      STUDENT MANAGEMENT SYSTEM V2");
            System.out.println("==========================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Total Students");
            System.out.println("8. Sort by ID");
            System.out.println("9. Sort by Name");
            System.out.println("10. Exit");

            choice = InputValidator.readInt(sc, "\nEnter Choice: ");

            switch (choice) {

                case 1:

                    int id = InputValidator.readInt(sc, "Enter ID: ");

                    String name = InputValidator.readString(sc, "Enter Name: ");

                    int age = InputValidator.readAge(sc);

                    String course = InputValidator.readString(sc, "Enter Course: ");

                    if (manager.addStudent(new Student(id, name, age, course))) {

                        FileManager.saveStudents(manager.getStudents());

                        System.out.println("\n✅ Student Added Successfully!");

                    } else {

                        System.out.println("\n❌ Student ID Already Exists!");
                    }

                    break;

                case 2:

                    manager.displayStudents();
                    break;

                case 3:

                    int searchId = InputValidator.readInt(sc, "Enter Student ID: ");

                    Student student = manager.searchStudent(searchId);

                    if (student != null)
                        System.out.println(student);
                    else
                        System.out.println("❌ Student Not Found.");

                    break;

                case 4:

                    String searchName = InputValidator.readString(sc, "Enter Student Name: ");

                    Student studentByName = manager.searchByName(searchName);

                    if (studentByName != null)
                        System.out.println(studentByName);
                    else
                        System.out.println("❌ Student Not Found.");

                    break;

                case 5:

                    int updateId = InputValidator.readInt(sc, "Enter Student ID: ");

                    String newName = InputValidator.readString(sc, "Enter New Name: ");

                    int newAge = InputValidator.readAge(sc);

                    String newCourse = InputValidator.readString(sc, "Enter New Course: ");

                    if (manager.updateStudent(updateId, newName, newAge, newCourse)) {

                        FileManager.saveStudents(manager.getStudents());

                        System.out.println("✅ Student Updated Successfully!");

                    } else {

                        System.out.println("❌ Student Not Found.");
                    }

                    break;

                case 6:

                    int deleteId = InputValidator.readInt(sc, "Enter Student ID: ");

                    if (manager.deleteStudent(deleteId)) {

                        FileManager.saveStudents(manager.getStudents());

                        System.out.println("✅ Student Deleted Successfully!");

                    } else {

                        System.out.println("❌ Student Not Found.");
                    }

                    break;

                case 7:

                    System.out.println("\n📊 Total Students : " + manager.getTotalStudents());

                    break;

                case 8:

                    manager.sortById();

                    FileManager.saveStudents(manager.getStudents());

                    System.out.println("✅ Students Sorted By ID.");

                    break;

                case 9:

                    manager.sortByName();

                    FileManager.saveStudents(manager.getStudents());

                    System.out.println("✅ Students Sorted By Name.");

                    break;

                case 10:

                    System.out.println("\n💾 Saving Data...");
                    FileManager.saveStudents(manager.getStudents());

                    System.out.println("❤️ Thank you for using Student Management System!");
                    System.out.println("Goodbye 👋");

                    break;

                default:

                    System.out.println("❌ Invalid Choice! Please try again.");
            }

        } while (choice != 10);

        sc.close();
    }
}