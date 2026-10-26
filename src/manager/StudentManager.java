package manager;

import model.Student;
import utils.ConsoleUI;

import java.util.*;

/**
 * Business logic manager for Student operations:
 * CRUD, search, filter, multi-criteria sorting, and academic statistics.
 */
public class StudentManager {

    private ArrayList<Student> students;

    public StudentManager() {
        this.students = new ArrayList<>();
    }

    /**
     * Adds a new student to the system.
     * Rejects duplicate student IDs.
     */
    public boolean addStudent(Student student) {
        if (student == null) {
            return false;
        }
        if (searchStudent(student.getId()) != null) {
            return false;
        }
        students.add(student);
        return true;
    }

    /**
     * Renders all students in formatted table.
     */
    public void displayStudents() {
        ConsoleUI.renderStudentTable(students, "ALL REGISTERED STUDENTS");
    }

    /**
     * Searches for a student by ID.
     */
    public Student searchStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    /**
     * Backward-compatible search returning the first student matching exact or partial name.
     */
    public Student searchByName(String name) {
        if (name == null || name.trim().isEmpty()) return null;
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name.trim())) {
                return student;
            }
        }
        return null;
    }

    /**
     * Searches for all students whose names contain the query string (case-insensitive).
     */
    public List<Student> searchAllByName(String query) {
        List<Student> results = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) {
            return results;
        }
        String lowerQuery = query.trim().toLowerCase();
        for (Student student : students) {
            if (student.getName().toLowerCase().contains(lowerQuery)) {
                results.add(student);
            }
        }
        return results;
    }

    /**
     * Filters students by course name (case-insensitive substring or match).
     */
    public List<Student> filterByCourse(String course) {
        List<Student> results = new ArrayList<>();
        if (course == null || course.trim().isEmpty()) {
            return results;
        }
        String lowerCourse = course.trim().toLowerCase();
        for (Student student : students) {
            if (student.getCourse().toLowerCase().contains(lowerCourse)) {
                results.add(student);
            }
        }
        return results;
    }

    /**
     * Backward-compatible update method.
     */
    public boolean updateStudent(int id, String newName, int newAge, String newCourse) {
        Student student = searchStudent(id);
        if (student == null) return false;

        student.setName(newName);
        student.setAge(newAge);
        student.setCourse(newCourse);
        return true;
    }

    /**
     * Full update method with GPA and Email.
     */
    public boolean updateStudent(int id, String newName, int newAge, String newCourse, double newGpa, String newEmail) {
        Student student = searchStudent(id);
        if (student == null) return false;

        student.setName(newName);
        student.setAge(newAge);
        student.setCourse(newCourse);
        student.setGpa(newGpa);
        student.setEmail(newEmail);
        return true;
    }

    /**
     * Deletes a student by ID.
     */
    public boolean deleteStudent(int id) {
        Student student = searchStudent(id);
        if (student == null) {
            return false;
        }
        return students.remove(student);
    }

    /**
     * Clears all students from the in-memory list.
     */
    public void clearAll() {
        students.clear();
    }

    /**
     * Total number of students.
     */
    public int getTotalStudents() {
        return students.size();
    }

    /**
     * Calculates the average age of all registered students.
     */
    public double getAverageAge() {
        if (students.isEmpty()) return 0.0;
        int totalAge = 0;
        for (Student s : students) {
            totalAge += s.getAge();
        }
        return (double) totalAge / students.size();
    }

    /**
     * Calculates the average GPA of all registered students.
     */
    public double getAverageGpa() {
        if (students.isEmpty()) return 0.0;
        double totalGpa = 0.0;
        for (Student s : students) {
            totalGpa += s.getGpa();
        }
        return totalGpa / students.size();
    }

    /**
     * Identifies the student with the highest GPA.
     */
    public Student getTopStudent() {
        if (students.isEmpty()) return null;
        Student top = students.get(0);
        for (Student s : students) {
            if (s.getGpa() > top.getGpa()) {
                top = s;
            }
        }
        return top;
    }

    /**
     * Identifies the student with the lowest GPA.
     */
    public Student getLowestGpaStudent() {
        if (students.isEmpty()) return null;
        Student lowest = students.get(0);
        for (Student s : students) {
            if (s.getGpa() < lowest.getGpa()) {
                lowest = s;
            }
        }
        return lowest;
    }

    /**
     * Produces a distribution map of student counts per course.
     */
    public Map<String, Integer> getCourseDistribution() {
        Map<String, Integer> counts = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        for (Student s : students) {
            String course = s.getCourse();
            counts.put(course, counts.getOrDefault(course, 0) + 1);
        }
        return counts;
    }

    // Sorting Operations
    public void sortById() {
        sortById(true);
    }

    public void sortById(boolean ascending) {
        Comparator<Student> comparator = Comparator.comparingInt(Student::getId);
        if (!ascending) {
            comparator = comparator.reversed();
        }
        students.sort(comparator);
    }

    public void sortByName() {
        sortByName(true);
    }

    public void sortByName(boolean ascending) {
        Comparator<Student> comparator = Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER);
        if (!ascending) {
            comparator = comparator.reversed();
        }
        students.sort(comparator);
    }

    public void sortByGpa(boolean ascending) {
        Comparator<Student> comparator = Comparator.comparingDouble(Student::getGpa);
        if (!ascending) {
            comparator = comparator.reversed();
        }
        students.sort(comparator);
    }

    public void sortByAge(boolean ascending) {
        Comparator<Student> comparator = Comparator.comparingInt(Student::getAge);
        if (!ascending) {
            comparator = comparator.reversed();
        }
        students.sort(comparator);
    }

    /**
     * Populates demo/sample student records for immediate testing.
     * Returns the number of newly added records.
     */
    public int loadSampleData() {
        Student[] samples = new Student[]{
                new Student(101, "Aarav Sharma", 20, "Computer Science", 3.85, "aarav.sharma@example.edu"),
                new Student(102, "Diya Patel", 21, "Data Science", 3.92, "diya.patel@example.edu"),
                new Student(103, "Rohan Verma", 22, "Mechanical Engineering", 3.40, "rohan.verma@example.edu"),
                new Student(104, "Ananya Iyer", 19, "Information Technology", 3.78, "ananya.iyer@example.edu"),
                new Student(105, "Kabir Mehta", 20, "Business Administration", 3.60, "kabir.mehta@example.edu"),
                new Student(106, "Sara Khan", 21, "Computer Science", 3.95, "sara.khan@example.edu")
        };

        int added = 0;
        for (Student sample : samples) {
            if (addStudent(sample)) {
                added++;
            }
        }
        return added;
    }

    // Getters and Setters
    public ArrayList<Student> getStudents() {
        return students;
    }

    public void setStudents(ArrayList<Student> students) {
        this.students = (students != null) ? students : new ArrayList<>();
    }
}