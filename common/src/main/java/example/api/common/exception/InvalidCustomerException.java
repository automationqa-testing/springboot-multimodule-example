package example.api.common.exception;

/**
 * Thrown when customer data fails validation.
 */
public class InvalidCustomerException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final String field;

    /**
     * Creates the exception.
     *
     * @param field   the field that is invalid
     * @param message what is wrong with it
     */
    public InvalidCustomerException(String field, String message) {
        super(field + ": " + message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
