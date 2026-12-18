package example.api.common.dto;

import java.util.Date;
import java.util.Objects;

/**
 * Customer data sent to and returned by the API.
 */
public class CustomerDto {

    private Long id;
    private String name;
    private String email;
    private Date createdAt;

    /**
     * Creates an empty customer, used by JSON binding.
     */
    public CustomerDto() {
    }

    /**
     * Creates a customer.
     *
     * @param id        the id, or null for a new customer
     * @param name      the name
     * @param email     the email address
     * @param createdAt when the customer was created
     */
    public CustomerDto(Long id, String name, String email, Date createdAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CustomerDto)) {
            return false;
        }
        CustomerDto that = (CustomerDto) o;
        return Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(email, that.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email);
    }

    @Override
    public String toString() {
        return "CustomerDto(id=" + id + ", name=" + name + ", email=" + email + ")";
    }
}
