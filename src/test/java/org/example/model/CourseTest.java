package org.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    private Department department;
    private Course course;

    @BeforeEach
    void setUp() {
        department = new Department("Mathematics");
        course = new Course("Calculus I", 3.0, department);
    }

    @Test
    void testCourseCreationAndId() {
        assertNotNull(course.getCourseId());
        assertEquals("Calculus I", course.getCourseName());
        assertEquals(3.0, course.getCredits());
        assertEquals(department, course.getDepartment());
    }

    @Test
    void testAddAssignmentAndWeightValidation() {
        course.addAssignment("Midterm", 40.0);
        course.addAssignment("Final Exam", 60.0);

        assertEquals(2, course.getAssignments().size());
        assertTrue(course.isAssignmentWeightValid());
    }

    @Test
    void testRegisterStudent() {
        Address address = new Address(456, "College Ave", "Montreal", Province.QC, "H3Z2Y7");
        Student student = new Student("Jane Smith", Gender.FEMALE, address, department);

        boolean registered = course.registerStudent(student);

        assertTrue(registered);
        assertTrue(course.getRegisteredStudents().contains(student));
        assertTrue(student.getRegisteredCourses().contains(course));
    }
}