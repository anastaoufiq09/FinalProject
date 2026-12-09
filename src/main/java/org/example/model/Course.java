package org.example.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.util.Util;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    public static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department != null ? department.getDepartmentId() : "D00", nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
    }

    public boolean isAssignmentWeightValid() {
        double totalWeight = 0;
        for (Assignment a : assignments) {
            totalWeight += a.getWeight();
        }
        return totalWeight == 100.0;
    }

    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) return false;
        registeredStudents.add(student);
        student.getRegisteredCourses().add(this);
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        return true;
    }

    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore(registeredStudents.size());
        }
    }

    public int[] calcStudentsAverage() {
        int[] finalScores = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            double weightedSum = 0;
            for (Assignment a : assignments) {
                if (i < a.getScores().size() && a.getScores().get(i) != null) {
                    weightedSum += a.getScores().get(i) * (a.getWeight() / 100.0);
                }
            }
            finalScores[i] = (int) Math.round(weightedSum);
        }
        return finalScores;
    }

    public void displayScores() {
        System.out.println("Course: " + courseName + " (" + courseId + ")");
        System.out.print(String.format("%-20s", ""));
        for (Assignment a : assignments) {
            System.out.print(String.format("%-15s", a.getAssignmentName()));
        }
        System.out.println(String.format("%-15s", "Final Score"));

        int[] finalScores = calcStudentsAverage();
        for (int i = 0; i < registeredStudents.size(); i++) {
            Student s = registeredStudents.get(i);
            System.out.print(String.format("%-20s", s.getStudentName()));
            for (Assignment a : assignments) {
                Integer score = (i < a.getScores().size()) ? a.getScores().get(i) : null;
                System.out.print(String.format("%-15s", score != null ? score : "-"));
            }
            System.out.println(String.format("%-15s", finalScores[i]));
        }

        System.out.print(String.format("%-20s", "Average"));
        for (Assignment a : assignments) {
            System.out.print(String.format("%-15.0f", a.calcAssignmentAvg()));
        }
        System.out.println();
    }

    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";
        return String.format("Course[ID: %s, Name: %s, Credits: %.1f, Dept: %s]", courseId, courseName, credits, deptName);
    }

    @Override
    public String toString() {
        List<String> studentSummaries = new ArrayList<>();
        if (registeredStudents != null) {
            for (Student s : registeredStudents) {
                studentSummaries.add(String.format("Student[ID: %s, Name: %s, Dept: %s]",
                        s.getStudentId(), s.getStudentName(), s.getDepartment() != null ? s.getDepartment().getDepartmentName() : "N/A"));
            }
        }
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName=" + (department != null ? department.getDepartmentName() : "N/A") +
                ", assignments=" + assignments +
                ", registeredStudents=" + studentSummaries +
                ", weightValid=" + isAssignmentWeightValid() +
                '}';
    }
}