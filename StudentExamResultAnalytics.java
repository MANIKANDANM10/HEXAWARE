import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

// Functional Interface
@FunctionalInterface
interface StudentFilter {
    boolean filter(Student s);
}

// Student Class
class Student {
    private final int studentId;
    private String studentName;
    private String course;
    private int marks;
    private boolean passed;

    public Student(int studentId, String studentName, String course,
                   int marks, boolean passed) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
        this.marks = marks;
        this.passed = passed;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourse() {
        return course;
    }

    public int getMarks() {
        return marks;
    }

    public boolean isPassed() {
        return passed;
    }

    @Override
    public String toString() {
        return studentName + " - " + marks;
    }
}

public class StudentExamResultAnalytics {

    public static void main(String[] args) {

        // 1. Store students in List
        List<Student> students = Arrays.asList(
                new Student(101, "Anu", "Java", 82, true),
                new Student(102, "Bala", "Java", 45, false),
                new Student(103, "Charan", "Python", 91, true),
                new Student(104, "Divya", "Java", 67, true),
                new Student(105, "Esha", "Python", 38, false),
                new Student(106, "Farhan", "DevOps", 74, true),
                new Student(107, "Gokul", "DevOps", 88, true),
                new Student(108, "Hari", "Java", 53, true),
                new Student(109, "Isha", "Python", 79, true),
                new Student(110, "John", "DevOps", 62, true),
                new Student(111, "Kavya", "Java", 95, true),
                new Student(112, "Lokesh", "Python", 49, false)
        );

        // 2. Extract unique courses using Set
        Set<String> courses = students.stream()
                .map(Student::getCourse)
                .collect(Collectors.toSet());

        System.out.println("Unique Courses (Set)");
        System.out.println(courses);

        // 3. Group students by course using Map
        Map<String, List<Student>> groupedStudents =
                students.stream()
                        .collect(Collectors.groupingBy(Student::getCourse));

        System.out.println("\nStudents Grouped by Course (Map)");
        groupedStudents.forEach((course, list) -> {
            String names = list.stream()
                    .map(Student::getStudentName)
                    .collect(Collectors.joining(", "));
            System.out.println(course + " -> [" + names + "]");
        });

        // 4. Filter passed students
        List<Student> passedStudents = students.stream()
                .filter(Student::isPassed)
                .collect(Collectors.toList());

        System.out.println("\nPassed Students (Filtered)");
        passedStudents.forEach(s ->
                System.out.print(s.getStudentName() + ", "));
        System.out.println();

        // 5. Statistics on passed students
        int totalMarks = passedStudents.stream()
                .mapToInt(Student::getMarks)
                .sum();

        double averageMarks = passedStudents.stream()
                .mapToInt(Student::getMarks)
                .average()
                .orElse(0);

        Student topper = passedStudents.stream()
                .max(Comparator.comparingInt(Student::getMarks))
                .orElse(null);

        System.out.println("\nTotal Marks of Passed Students");
        System.out.println(totalMarks);

        System.out.println("\nAverage Marks of Passed Students");
        System.out.printf("%.1f%n", averageMarks);

        System.out.println("\nHighest Marks Scorer");
        System.out.println(topper.getStudentName() +
                " - " + topper.getMarks());

        // 6. Sort passed students
        List<Student> sortedPassed = passedStudents.stream()
                .sorted(
                        Comparator.comparingInt(Student::getMarks)
                                .reversed()
                                .thenComparing(Student::getStudentName)
                )
                .collect(Collectors.toList());

        System.out.println("\nSorted Passed Students (Marks ↓, Name ↑)");
        sortedPassed.forEach(System.out::println);

        // 7. Course-wise Total Marks
        Map<String, Integer> courseWiseMarks =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getCourse,
                                Collectors.summingInt(Student::getMarks)
                        ));

        System.out.println("\nCourse-wise Total Marks (Map)");
        courseWiseMarks.forEach(
                (course, marks) ->
                        System.out.println(course + " -> " + marks)
        );

        // 8. Optional Search
        Optional<Student> student110 =
                students.stream()
                        .filter(s -> s.getStudentId() == 110)
                        .findFirst();

        System.out.println("\nOptional Search Result (studentId = 110)");
        student110.ifPresentOrElse(
                s -> System.out.println(
                        "Student found: "
                                + s.getStudentName()
                                + " - "
                                + s.getCourse()
                                + " - "
                                + s.getMarks()),
                () -> System.out.println("Student not found")
        );

        // 9. Functional Interface Filter
        StudentFilter highScorer = s -> s.getMarks() >= 75;

        System.out.println(
                "\nStudents with Marks >= 75 (Functional Interface Filter)"
        );

        students.stream()
                .filter(highScorer::filter)
                .forEach(System.out::println);

        // 10. Method Reference
        System.out.println(
                "\nFinal Report Printed Using Method Reference"
        );

        sortedPassed.forEach(System.out::println);
    }
}