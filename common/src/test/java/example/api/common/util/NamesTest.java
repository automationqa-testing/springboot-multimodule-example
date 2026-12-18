package example.api.common.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class NamesTest {

    @Test
    void normalizeTrimsAndCollapsesSpaces() {
        assertEquals("Ada Lovelace", Names.normalize("  Ada    Lovelace "));
    }

    @Test
    void normalizeReturnsNullForNullOrBlank() {
        assertNull(Names.normalize(null));
        assertNull(Names.normalize("   "));
    }

    @Test
    void initialsUseFirstLetterOfEachPart() {
        assertEquals("AL", Names.initials("ada lovelace"));
        assertEquals("GBH", Names.initials(" Grace  Brewster Hopper "));
    }

    @Test
    void initialsOfBlankAreEmpty() {
        assertEquals("", Names.initials(null));
        assertEquals("", Names.initials(" "));
    }
}
