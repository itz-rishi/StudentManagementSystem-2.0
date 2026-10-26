import manager.StudentManager;
import model.Student;
import utils.FileManager;

import java.io.File;
import java.io.FileWriter;
import java.util.List;
import java.util.Map;

/**
 * Self-contained unit & integration test runner for Student Management System v2.0.
 * Runs directly on the standard Java runtime without requiring third-party testing frameworks.
 */
public class TestRunner {

    private static int testsRun = 0;
    private static int testsPassed = 0;
    private static int testsFailed = 0;

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("       RUNNING AUTOMATED TEST SUITE - SMS v2.0");
        System.out.println("============================================================\n");

        testStudentModel();
        testStudentManagerAddAndDuplicates();
        testSearchByIdAndName();
        testFilterByCourse();
        testUpdateStudent();
        testDeleteStudent();
        testSorting();
        testStatisticsCalculation();
        testFileManagerPersistence();
        testFileManagerCorruptedLineResilience();
        testExportFeatures();

        System.out.println("\n============================================================");
        System.out.printf("TEST SUMMARY: Total: %d | Passed: %d | Failed: %d%n", testsRun, testsPassed, testsFailed);
        System.out.println("============================================================");

        if (testsFailed > 0) {
            System.err.println("❌ Some tests failed!");
            System.exit(1);
        } else {
            System.out.println("✅ All tests passed successfully!");
        }
    }

    private static void assertEquals(String testName, Object expected, Object actual) {
        testsRun++;
        if ((expected == null && actual == null) || (expected != null && expected.equals(actual))) {
            testsPassed++;
            System.out.println("  [PASS] " + testName);
        } else {
            testsFailed++;
            System.err.println("  [FAIL] " + testName + " | Expected: " + expected + ", Got: " + actual);
        }
    }

    private static void assertTrue(String testName, boolean condition) {
        assertEquals(testName, true, condition);
    }

    private static void testStudentModel() {
        System.out.println("--- Testing Student Model ---");
        Student s = new Student(1, "Test User", 21, "CS", 3.8, "test@test.edu");
        assertEquals("Student ID getter", 1, s.getId());
        assertEquals("Student Name getter", "Test User", s.getName());
        assertEquals("Student Age getter", 21, s.getAge());
        assertEquals("Student Course getter", "CS", s.getCourse());
        assertEquals("Student GPA getter", 3.8, s.getGpa());
        assertEquals("Student Email getter", "test@test.edu", s.getEmail());

        String csv = s.toCsv();
        assertEquals("Student CSV formatting", "1,Test User,21,CS,3.8,test@test.edu", csv);

        Student s4 = new Student(2, "Legacy User", 22, "EE");
        assertEquals("Backward compatible constructor GPA", 0.0, s4.getGpa());
        assertEquals("Backward compatible constructor Email", "N/A", s4.getEmail());
    }

    private static void testStudentManagerAddAndDuplicates() {
        System.out.println("\n--- Testing StudentManager Add & Duplicate Prevention ---");
        StudentManager manager = new StudentManager();
        assertTrue("Add student 1", manager.addStudent(new Student(1, "Alice", 20, "CS", 3.9, "alice@test.edu")));
        assertTrue("Add student 2", manager.addStudent(new Student(2, "Bob", 22, "Math", 3.5, "bob@test.edu")));
        assertEquals("Total students should be 2", 2, manager.getTotalStudents());

        // Duplicate test
        boolean duplicateAdded = manager.addStudent(new Student(1, "Alice Clone", 25, "Physics", 2.5, "clone@test.edu"));
        assertTrue("Duplicate ID must be rejected", !duplicateAdded);
        assertEquals("Total count stays 2", 2, manager.getTotalStudents());
    }

    private static void testSearchByIdAndName() {
        System.out.println("\n--- Testing Search Operations ---");
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student(10, "John Doe", 20, "CS", 3.6, "john.doe@test.edu"));
        manager.addStudent(new Student(20, "Jane Doe", 21, "Biology", 3.9, "jane.doe@test.edu"));
        manager.addStudent(new Student(30, "Alice Smith", 22, "CS", 3.4, "alice@test.edu"));

        Student found = manager.searchStudent(10);
        assertTrue("Search ID 10 exists", found != null);
        assertEquals("Search ID 10 name", "John Doe", found.getName());

        assertTrue("Search non-existent ID 999 is null", manager.searchStudent(999) == null);

        List<Student> doeList = manager.searchAllByName("Doe");
        assertEquals("Search by substring 'Doe' returns 2 records", 2, doeList.size());

        List<Student> smithList = manager.searchAllByName("smith");
        assertEquals("Search case-insensitive 'smith' returns 1 record", 1, smithList.size());

        List<Student> noneList = manager.searchAllByName("Nobody");
        assertEquals("Search missing query returns 0", 0, noneList.size());
    }

    private static void testFilterByCourse() {
        System.out.println("\n--- Testing Course Filtering ---");
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student(1, "A", 20, "Computer Science", 3.5, "a@test.edu"));
        manager.addStudent(new Student(2, "B", 21, "Data Science", 3.8, "b@test.edu"));
        manager.addStudent(new Student(3, "C", 22, "Computer Science", 3.9, "c@test.edu"));

        List<Student> csStudents = manager.filterByCourse("Computer");
        assertEquals("Filter by 'Computer' finds 2 students", 2, csStudents.size());

        List<Student> dsStudents = manager.filterByCourse("Data");
        assertEquals("Filter by 'Data' finds 1 student", 1, dsStudents.size());

        List<Student> eeStudents = manager.filterByCourse("Electrical");
        assertEquals("Filter by 'Electrical' finds 0", 0, eeStudents.size());
    }

    private static void testUpdateStudent() {
        System.out.println("\n--- Testing Student Update ---");
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student(100, "Old Name", 20, "Old Course", 3.0, "old@test.edu"));

        boolean updateSuccess = manager.updateStudent(100, "New Name", 21, "New Course", 3.95, "new@test.edu");
        assertTrue("Update existing student returns true", updateSuccess);

        Student updated = manager.searchStudent(100);
        assertEquals("Name updated", "New Name", updated.getName());
        assertEquals("Age updated", 21, updated.getAge());
        assertEquals("Course updated", "New Course", updated.getCourse());
        assertEquals("GPA updated", 3.95, updated.getGpa());
        assertEquals("Email updated", "new@test.edu", updated.getEmail());

        boolean updateNonExistent = manager.updateStudent(999, "X", 30, "Y", 3.0, "z@test.edu");
        assertTrue("Update non-existent returns false", !updateNonExistent);
    }

    private static void testDeleteStudent() {
        System.out.println("\n--- Testing Student Deletion ---");
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student(50, "To Delete", 20, "Art", 2.8, "art@test.edu"));
        assertEquals("Initial count is 1", 1, manager.getTotalStudents());

        boolean deleted = manager.deleteStudent(50);
        assertTrue("Delete existing returns true", deleted);
        assertEquals("Count after deletion is 0", 0, manager.getTotalStudents());
        assertTrue("Search deleted is null", manager.searchStudent(50) == null);

        boolean deleteAgain = manager.deleteStudent(50);
        assertTrue("Delete already deleted returns false", !deleteAgain);
    }

    private static void testSorting() {
        System.out.println("\n--- Testing Sorting Functions ---");
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student(30, "Charlie", 23, "CS", 3.2, "c@test.edu"));
        manager.addStudent(new Student(10, "Alice", 19, "Math", 3.9, "a@test.edu"));
        manager.addStudent(new Student(20, "Bob", 21, "Physics", 3.5, "b@test.edu"));

        // Sort by ID Ascending
        manager.sortById(true);
        assertEquals("Sort ID Asc 1st", 10, manager.getStudents().get(0).getId());
        assertEquals("Sort ID Asc 3rd", 30, manager.getStudents().get(2).getId());

        // Sort by ID Descending
        manager.sortById(false);
        assertEquals("Sort ID Desc 1st", 30, manager.getStudents().get(0).getId());

        // Sort by Name Ascending
        manager.sortByName(true);
        assertEquals("Sort Name Asc 1st", "Alice", manager.getStudents().get(0).getName());
        assertEquals("Sort Name Asc 3rd", "Charlie", manager.getStudents().get(2).getName());

        // Sort by GPA Descending (Highest first)
        manager.sortByGpa(false);
        assertEquals("Sort GPA Desc 1st", 3.9, manager.getStudents().get(0).getGpa());

        // Sort by Age Ascending
        manager.sortByAge(true);
        assertEquals("Sort Age Asc 1st", 19, manager.getStudents().get(0).getAge());
    }

    private static void testStatisticsCalculation() {
        System.out.println("\n--- Testing Statistics Calculation ---");
        StudentManager manager = new StudentManager();
        manager.addStudent(new Student(1, "A", 20, "CS", 4.0, "a@test.edu"));
        manager.addStudent(new Student(2, "B", 30, "CS", 3.0, "b@test.edu"));
        manager.addStudent(new Student(3, "C", 25, "Math", 3.5, "c@test.edu"));

        assertEquals("Average Age", 25.0, manager.getAverageAge());
        assertEquals("Average GPA", 3.5, Math.round(manager.getAverageGpa() * 100.0) / 100.0);

        Student top = manager.getTopStudent();
        assertTrue("Top student found", top != null);
        assertEquals("Top student ID", 1, top.getId());

        Student low = manager.getLowestGpaStudent();
        assertTrue("Lowest student found", low != null);
        assertEquals("Lowest student ID", 2, low.getId());

        Map<String, Integer> dist = manager.getCourseDistribution();
        assertEquals("CS count is 2", Integer.valueOf(2), dist.get("CS"));
        assertEquals("Math count is 1", Integer.valueOf(1), dist.get("Math"));
    }

    private static void testFileManagerPersistence() {
        System.out.println("\n--- Testing FileManager Persistence ---");
        String tempPath = "out/test_students.txt";
        File tempFile = new File(tempPath);
        if (tempFile.exists()) tempFile.delete();

        StudentManager manager = new StudentManager();
        manager.addStudent(new Student(101, "Persist One", 20, "CS", 3.8, "p1@test.edu"));
        manager.addStudent(new Student(102, "Persist Two", 21, "Bio", 3.7, "p2@test.edu"));

        boolean saved = FileManager.saveStudentsToFile(tempPath, manager.getStudents(), true);
        assertTrue("File save successful", saved);
        assertTrue("File exists on disk", tempFile.exists());

        List<Student> loaded = FileManager.loadStudentsFromFile(tempPath);
        assertEquals("Loaded count matches saved count", 2, loaded.size());
        assertEquals("Loaded student 1 ID", 101, loaded.get(0).getId());
        assertEquals("Loaded student 1 GPA", 3.8, loaded.get(0).getGpa());
        assertEquals("Loaded student 2 Email", "p2@test.edu", loaded.get(1).getEmail());

        tempFile.delete();
    }

    private static void testFileManagerCorruptedLineResilience() {
        System.out.println("\n--- Testing Corrupted Line Resilience ---");
        String tempCorruptPath = "out/test_corrupt.txt";
        File tempFile = new File(tempCorruptPath);
        try {
            if (tempFile.getParentFile() != null) tempFile.getParentFile().mkdirs();
            FileWriter fw = new FileWriter(tempFile);
            fw.write("# Comment line should be ignored\n");
            fw.write("201,Valid Student,22,Engineering,3.9,eng@test.edu\n");
            fw.write("INVALID,LINE,WITH,BAD,DATA,FORMAT\n");
            fw.write("INCOMPLETE_ROW\n");
            fw.write("202,Another Valid,20,Math,3.6,math@test.edu\n");
            fw.close();

            List<Student> loaded = FileManager.loadStudentsFromFile(tempCorruptPath);
            assertEquals("Only valid rows loaded despite corrupted lines", 2, loaded.size());
            assertEquals("First valid ID", 201, loaded.get(0).getId());
            assertEquals("Second valid ID", 202, loaded.get(1).getId());
        } catch (Exception e) {
            assertTrue("Exception writing test file: " + e.getMessage(), false);
        } finally {
            if (tempFile.exists()) tempFile.delete();
        }
    }

    private static void testExportFeatures() {
        System.out.println("\n--- Testing CSV & Report Export ---");
        StudentManager manager = new StudentManager();
        manager.loadSampleData();

        String csvExportPath = "out/test_export.csv";
        boolean csvExported = FileManager.exportToCsv(csvExportPath, manager.getStudents());
        assertTrue("CSV export succeeded", csvExported);
        File csvFile = new File(csvExportPath);
        assertTrue("CSV file exists and has size > 0", csvFile.exists() && csvFile.length() > 0);
        csvFile.delete();

        String reportPath = "out/test_report.txt";
        boolean reportExported = FileManager.exportSummaryReport(reportPath, manager);
        assertTrue("Report export succeeded", reportExported);
        File reportFile = new File(reportPath);
        assertTrue("Report file exists and has size > 0", reportFile.exists() && reportFile.length() > 0);
        reportFile.delete();
    }
}
