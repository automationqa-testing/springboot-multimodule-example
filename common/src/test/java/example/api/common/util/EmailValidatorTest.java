package example.api.common.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EmailValidatorTest {

    @Test
    void acceptsNormalAddress() {
        assertTrue(EmailValidator.isValid("ada@example.com"));
        assertTrue(EmailValidator.isValid("first.last+tag@mail.example.org"));
    }

    @Test
    void rejectsNullAndEmpty() {
        assertFalse(EmailValidator.isValid(null));
        assertFalse(EmailValidator.isValid(""));
    }

    @Test
    void rejectsBadShapes() {
        assertFalse(EmailValidator.isValid("no-at-sign.example.com"));
        assertFalse(EmailValidator.isValid("two@@example.com"));
        assertFalse(EmailValidator.isValid("ada@localhost"));
        assertFalse(EmailValidator.isValid("ada lovelace@example.com"));
    }

    @Test
    void rejectsTooLong() {
        StringBuilder local = new StringBuilder();
        for (int i = 0; i < 250; i++) {
            local.append('a');
        }
        assertFalse(EmailValidator.isValid(local + "@example.com"));
    }
}
