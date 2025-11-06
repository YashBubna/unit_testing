package test;

import main.utils.StringUtils;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    private StringUtils utils;

    @BeforeEach
    void setUp() {
        utils = new StringUtils();
    }

    @ParameterizedTest
    @CsvSource({
            "madam, true",
            "racecar, true",
            "hello, false",
            "level, true",
            "World, false",
            "'', true",
            "' ', false"
    })
    public boolean isPalindrome(String input) {
        if (input == null || input.trim().isEmpty()) return false;
        String reversed = new StringBuilder(input).reverse().toString();
        return input.equalsIgnoreCase(reversed);
    }

    @Test
    void testReverse() {
        assertEquals("olleh", utils.reverse("hello"));
        assertNull(utils.reverse(null));
    }

    @Test
    void testIsBlank() {
        assertTrue(utils.isBlank(null));
        assertTrue(utils.isBlank("  "));
        assertTrue(utils.isBlank(""));
        assertFalse(utils.isBlank("hello"));
    }

    @AfterEach
    void afterEach() {
        System.out.println("Finished StringUtils test.");
    }
}
