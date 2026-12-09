package org.example.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.util.Util;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
    public static int nextId = 1;

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);
        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }
        return true;
    }

    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }
        int index = course.getRegisteredStudents().indexOf(this);
        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);
        if (index != -1) {
            for (Assignment assignment : course.getAssignments()) {
                if (index < assignment.getScores().size()) {
                    assignment.getScores().remove(index);
                }
            }
        }
        return true;
    }

    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : "N/A";
        return String.format("Student[ID: %s, Name: %s, Dept: %s]", studentId, studentName, deptName);
    }

    @Override
    public String toString() {
        List<String> courseSummaries = new ArrayList<>();
        if (registeredCourses != null) {
            for (Course c : registeredCourses) {
                courseSummaries.add(c.toSimplifiedString());
            }
        }
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=" + courseSummaries +
                '}';
    }
}