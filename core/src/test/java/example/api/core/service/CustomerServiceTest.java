package example.api.core.service;

import example.api.common.dto.CustomerDto;
import example.api.common.exception.CustomerNotFoundException;
import example.api.common.exception.InvalidCustomerException;
import example.api.core.mapper.CustomerMapper;
import example.api.core.repository.InMemoryCustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomerServiceTest {

    private CustomerService service;

    @BeforeEach
    void setUp() {
        service = new CustomerService(new InMemoryCustomerRepository(), new CustomerMapper());
    }

    @Test
    void createCleansNameAndEmail() {
        CustomerDto created = service.create(new CustomerDto(null, "  Ada   Lovelace ", " Ada@Example.COM ", null));
        assertNotNull(created.getId());
        assertEquals("Ada Lovelace", created.getName());
        assertEquals("ada@example.com", created.getEmail());
        assertNotNull(created.getCreatedAt());
    }

    @Test
    void createRejectsMissingCustomer() {
        InvalidCustomerException e = assertThrows(InvalidCustomerException.class, () -> service.create(null));
        assertEquals("customer", e.getField());
    }

    @Test
    void createRejectsBlankName() {
        InvalidCustomerException e = assertThrows(InvalidCustomerException.class,
                () -> service.create(new CustomerDto(null, "  ", "a@example.com", null)));
        assertEquals("name", e.getField());
    }

    @Test
    void createRejectsBadOrMissingEmail() {
        assertThrows(InvalidCustomerException.class,
                () -> service.create(new CustomerDto(null, "Ada", "not-an-email", null)));
        assertThrows(InvalidCustomerException.class,
                () -> service.create(new CustomerDto(null, "Ada", null, null)));
    }

    @Test
    void createRejectsDuplicateEmail() {
        service.create(new CustomerDto(null, "Ada", "ada@example.com", null));
        InvalidCustomerException e = assertThrows(InvalidCustomerException.class,
                () -> service.create(new CustomerDto(null, "Another Ada", "ADA@example.com", null)));
        assertTrue(e.getMessage().contains("already used"));
    }

    @Test
    void findAllIsOrderedById() {
        CustomerDto first = service.create(new CustomerDto(null, "Ada", "ada@example.com", null));
        CustomerDto second = service.create(new CustomerDto(null, "Grace", "grace@example.com", null));
        List<CustomerDto> all = service.findAll();
        assertEquals(2, all.size());
        assertEquals(first.getId(), all.get(0).getId());
        assertEquals(second.getId(), all.get(1).getId());
    }

    @Test
    void findByIdAndDelete() {
        CustomerDto created = service.create(new CustomerDto(null, "Ada", "ada@example.com", null));
        assertEquals("Ada", service.findById(created.getId()).getName());

        service.delete(created.getId());
        assertThrows(CustomerNotFoundException.class, () -> service.findById(created.getId()));
        assertThrows(CustomerNotFoundException.class, () -> service.delete(created.getId()));
    }
}
