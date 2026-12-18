package example.api.common.dto;

import example.api.common.exception.CustomerNotFoundException;
import example.api.common.exception.InvalidCustomerException;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomerDtoTest {

    @Test
    void equalCustomersHaveSameHashCode() {
        CustomerDto a = new CustomerDto(1L, "Ada", "ada@example.com", new Date(0));
        CustomerDto b = new CustomerDto(1L, "Ada", "ada@example.com", new Date(1000));
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void differentEmailIsNotEqual() {
        CustomerDto a = new CustomerDto(1L, "Ada", "ada@example.com", null);
        CustomerDto b = new CustomerDto(1L, "Ada", "other@example.com", null);
        assertNotEquals(a, b);
        assertNotEquals(a, "not a customer");
    }

    @Test
    void settersAndToString() {
        CustomerDto dto = new CustomerDto();
        dto.setId(7L);
        dto.setName("Grace");
        dto.setEmail("grace@example.com");
        Date created = new Date(42);
        dto.setCreatedAt(created);
        assertEquals(created, dto.getCreatedAt());
        assertTrue(dto.toString().contains("Grace"));
    }

    @Test
    void exceptionsCarryDetails() {
        CustomerNotFoundException notFound = new CustomerNotFoundException(5L);
        assertEquals(5L, notFound.getCustomerId());
        assertEquals("Customer 5 not found", notFound.getMessage());

        InvalidCustomerException invalid = new InvalidCustomerException("email", "is required");
        assertEquals("email", invalid.getField());
        assertEquals("email: is required", invalid.getMessage());
    }
}
