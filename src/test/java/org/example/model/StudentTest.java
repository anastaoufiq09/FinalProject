package org.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    private Department department;
    private Address address;
    private Student student;

    @BeforeEach
    void setUp() {
        department = new Department("Computer Science");
        address = new Address(123, "Main St", "Toronto", Province.ON, "A1A1A1");
        student = new Student("John Doe", Gender.MALE, address, department);
    }

    @Test
    void testStudentCreationAndIdGeneration() {
        assertNotNull(student.getStudentId());
        assertEquals("John Doe", student.getStudentName());
        assertEquals(Gender.MALE, student.getGender());
        assertEquals(department, student.getDepartment());
    }

    @Test
    void testRegisterCourse() {
        Course course = new Course("Java Programming", 3.0, department);

        boolean registered = student.registerCourse(course);

        assertTrue(registered);
        assertTrue(student.getRegisteredCourses().contains(course));
        assertTrue(course.getRegisteredStudents().contains(student));
    }

    @Test
    void testDropCourse() {
        Course course = new Course("Data Structures", 3.0, department);
        student.registerCourse(course);

        boolean dropped = student.dropCourse(course);

        assertTrue(dropped);
        assertFalse(student.getRegisteredCourses().contains(course));
        assertFalse(course.getRegisteredStudents().contains(student));
    }
}