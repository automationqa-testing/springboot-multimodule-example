package example.api.common.util;

/**
 * Helpers for person names.
 */
public final class Names {

    private Names() {
    }

    /**
     * Trims a name and collapses runs of whitespace to one space.
     *
     * @param name the name, may be null
     * @return the cleaned name, or null when the name is null or blank
     */
    public static String normalize(String name) {
        if (name == null) {
            return null;
        }
        String trimmed = name.trim().replaceAll("\\s+", " ");
        return trimmed.isEmpty() ? null : trimmed;
    }

    /**
     * Builds initials from a name, e.g. "Ada Lovelace" gives "AL".
     *
     * @param name the name, may be null
     * @return the upper-case initials, or an empty string
     */
    public static String initials(String name) {
        String normalized = normalize(name);
        if (normalized == null) {
            return "";
        }
        StringBuilder initials = new StringBuilder();
        for (String part : normalized.split(" ")) {
            initials.append(Character.toUpperCase(part.charAt(0)));
        }
        return initials.toString();
    }
}
