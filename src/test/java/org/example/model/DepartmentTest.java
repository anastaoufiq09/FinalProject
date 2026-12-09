package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DepartmentTest {

    @Test
    void testDepartmentNameValidation() {
        assertTrue(Department.isDepartmentNameValid("Computer Science"));
        assertFalse(Department.isDepartmentNameValid("CS123"));
        assertFalse(Department.isDepartmentNameValid(null));
    }

    @Test
    void testDepartmentCreationAndTitleCase() {
        Department dept = new Department("computer science");
        assertNotNull(dept.getDepartmentId());
        assertEquals("Computer Science", dept.getDepartmentName());
    }
}