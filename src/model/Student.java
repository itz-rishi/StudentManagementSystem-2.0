package model;

import java.util.Objects;

/**
 * Represents a student entity in the Student Management System.
 * Encapsulates student demographic and academic information.
 */
public class Student {

    private int id;
    private String name;
    private int age;
    private String course;
    private double gpa;
    private String email;

    /**
     * Backward-compatible 4-parameter constructor.
     * Initializes GPA to 0.0 and email to "N/A".
     */
    public Student(int id, String name, int age, String course) {
        this(id, name, age, course, 0.0, "N/A");
    }

    /**
     * Full constructor for Student entity.
     *
     * @param id     Unique student identifier
     * @param name   Full student name
     * @param age    Student age
     * @param course Enrolled academic course/department
     * @param gpa    Grade Point Average (0.0 to 4.0)
     * @param email  Student institutional/personal email address
     */
    public Student(int id, String name, int age, String course, double gpa, String email) {
        this.id = id;
        this.name = name != null ? name.trim() : "";
        this.age = age;
        this.course = course != null ? course.trim() : "";
        this.gpa = Math.round(gpa * 100.0) / 100.0;
        this.email = (email != null && !email.trim().isEmpty()) ? email.trim() : "N/A";
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public double getGpa() {
        return gpa;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name != null ? name.trim() : "";
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course != null ? course.trim() : "";
    }

    public void setGpa(double gpa) {
        this.gpa = Math.round(gpa * 100.0) / 100.0;
    }

    public void setEmail(String email) {
        this.email = (email != null && !email.trim().isEmpty()) ? email.trim() : "N/A";
    }

    /**
     * Formats student record as a CSV string for file storage.
     */
    public String toCsv() {
        return id + "," + sanitizeCsv(name) + "," + age + "," + sanitizeCsv(course) + "," + gpa + "," + sanitizeCsv(email);
    }

    /**
     * Helper to sanitize CSV field values.
     */
    private static String sanitizeCsv(String val) {
        if (val == null) return "";
        return val.replace(",", ";").trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %-5d | Name: %-20s | Age: %-3d | Course: %-22s | GPA: %-4.2f | Email: %s",
                id,
                name,
                age,
                course,
                gpa,
                email
        );
    }
}