package utils;

import model.Student;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "data/students.txt";

    // Save Students
    public static void saveStudents(ArrayList<Student> students) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Student student : students) {

                writer.write(
                        student.getId() + "," +
                                student.getName() + "," +
                                student.getAge() + "," +
                                student.getCourse()
                );

                writer.newLine();
            }

            System.out.println("💾 Students saved successfully.");

        } catch (IOException e) {

            System.out.println("Error while saving students.");
        }
    }

    // Load Students
    public static ArrayList<Student> loadStudents() {

        ArrayList<Student> students = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 4) {

                    students.add(
                            new Student(
                                    Integer.parseInt(data[0]),
                                    data[1],
                                    Integer.parseInt(data[2]),
                                    data[3]
                            )
                    );
                }
            }

        } catch (IOException e) {

            System.out.println("Error while loading students.");
        }

        return students;
    }
}