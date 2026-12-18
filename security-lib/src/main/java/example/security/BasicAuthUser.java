package example.security;

import java.util.Base64;

/**
 * Reads the user name from an HTTP Basic Authorization header, e.g. for audit logs.
 */
public final class BasicAuthUser {

    private static final String PREFIX = "Basic ";

    private BasicAuthUser() {
    }

    /**
     * Gets the user name from a Basic Authorization header.
     *
     * @param authorizationHeader the header value, may be null
     * @return the user name, or null when the header is missing or not valid Basic credentials
     */
    public static String userName(String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith(PREFIX)) {
            return null;
        }
        String decoded;
        try {
            // Seeded spotbugs finding (DM_DEFAULT_ENCODING): no charset given.
            decoded = new String(Base64.getDecoder().decode(authorizationHeader.substring(PREFIX.length())));
        } catch (IllegalArgumentException e) {
            return null;
        }
        int colon = decoded.indexOf(':');
        if (colon <= 0) {
            return null;
        }
        // Seeded PMD finding (UselessParentheses).
        return (decoded.substring(0, colon));
    }
}
