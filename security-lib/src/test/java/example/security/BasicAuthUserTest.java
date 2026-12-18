package example.security;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class BasicAuthUserTest {

    @Test
    void readsUserName() {
        assertEquals("admin", BasicAuthUser.userName(basic("admin:password")));
    }

    @Test
    void missingOrOtherSchemeGivesNull() {
        assertNull(BasicAuthUser.userName(null));
        assertNull(BasicAuthUser.userName("Bearer abc"));
    }

    @Test
    void badCredentialsGiveNull() {
        assertNull(BasicAuthUser.userName("Basic not-base64!"));
        assertNull(BasicAuthUser.userName(basic("no-colon")));
        assertNull(BasicAuthUser.userName(basic(":password")));
    }

    private static String basic(String credentials) {
        return "Basic " + Base64.getEncoder().encodeToString(credentials.getBytes(StandardCharsets.UTF_8));
    }
}
