package org.example.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AssignmentTest {

    private Assignment assignment;

    @BeforeEach
    void setUp() {
        assignment = new Assignment("Homework 1", 20.0);
    }

    @Test
    void testAssignmentCreation() {
        assertNotNull(assignment.getAssignmentId());
        assertEquals("Homework 1", assignment.getAssignmentName());
        assertEquals(20.0, assignment.getWeight());
        assertNotNull(assignment.getScores());
    }

    @Test
    void testGenerateRandomScoresAndAverage() {
        assignment.generateRandomScore(5);

        assertEquals(5, assignment.getScores().size());

        double average = assignment.calcAssignmentAvg();
        assertTrue(average >= 0.0 && average <= 100.0);
    }
}