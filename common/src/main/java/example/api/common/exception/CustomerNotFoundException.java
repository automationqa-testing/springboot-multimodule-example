package example.api.common.exception;

/**
 * Thrown when no customer has the requested id.
 */
public class CustomerNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final Long customerId;

    /**
     * Creates the exception.
     *
     * @param customerId the id that was not found
     */
    public CustomerNotFoundException(Long customerId) {
        super("Customer " + customerId + " not found");
        this.customerId = customerId;
    }

    public Long getCustomerId() {
        return customerId;
    }
}
