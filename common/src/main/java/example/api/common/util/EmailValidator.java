package example.api.common.util;

import java.util.regex.Pattern;

/**
 * Checks the shape of an email address.
 */
public final class EmailValidator {

    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private static final int MAX_LENGTH = 254;

    private EmailValidator() {
    }

    /**
     * Tells whether the text looks like an email address.
     *
     * @param email the text to check
     * @return true if it has one @, a domain with a dot, no spaces and at most 254 characters
     */
    public static boolean isValid(String email) {
        if (email == null || email.isEmpty() || email.length() > MAX_LENGTH) {
            return false;
        }
        return EMAIL.matcher(email).matches();
    }
}
