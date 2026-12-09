package org.example.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UtilTest {

    @Test
    void testToTitleCase() {
        assertEquals("Computer Science", Util.toTitleCase("computer science"));
        assertEquals("John Doe", Util.toTitleCase("JOHN DOE"));
        assertNull(Util.toTitleCase(null));
        assertEquals("", Util.toTitleCase(""));
    }
}