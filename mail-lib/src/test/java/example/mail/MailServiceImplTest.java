package example.mail;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MailServiceImplTest {

    private MailServiceImpl service;

    @BeforeEach
    void setUp() {
        MailProperties properties = new MailProperties();
        properties.setDefaultSubject("Default subject");
        service = new MailServiceImpl(properties);
    }

    @Test
    void usesDefaultSubjectWhenNoneGiven() {
        assertEquals("Default subject", service.resolveSubject(null));
        assertEquals("Default subject", service.resolveSubject("   "));
    }

    @Test
    void keepsGivenSubjectTrimmed() {
        assertEquals("Hello", service.resolveSubject("  Hello "));
    }

    @Test
    void sendEmailNeedsText() {
        assertThrows(IllegalArgumentException.class, () -> service.sendEmail("Hi", null));
        assertThrows(IllegalArgumentException.class, () -> service.sendEmail("Hi", " "));
        assertDoesNotThrow(() -> service.sendEmail(null, "Body"));
    }

    @Test
    void propertiesToStringShowsSubject() {
        MailProperties properties = new MailProperties();
        properties.setDefaultSubject("Welcome");
        assertTrue(properties.toString().contains("Welcome"));
    }

    @Test
    void configurationLoads() {
        assertDoesNotThrow(() -> new MailConfiguration().postConstruct());
    }
}
