package example.api.core.repository;

import example.api.core.entity.Customer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InMemoryCustomerRepositoryTest {

    private final InMemoryCustomerRepository repository = new InMemoryCustomerRepository();

    @Test
    void saveGivesNewIdsAndKeepsExistingOnes() {
        Customer first = repository.save(customer("Ada"));
        Customer second = repository.save(customer("Grace"));
        assertEquals(1L, first.getId());
        assertEquals(2L, second.getId());

        first.setName("Ada L.");
        repository.save(first);
        assertEquals(2, repository.findAll().size());
        assertEquals("Ada L.", repository.findById(1L).get().getName());
    }

    @Test
    void findByNullOrUnknownIdIsEmpty() {
        assertFalse(repository.findById(null).isPresent());
        assertFalse(repository.findById(99L).isPresent());
    }

    @Test
    void deleteById() {
        Customer saved = repository.save(customer("Ada"));
        assertTrue(repository.deleteById(saved.getId()));
        assertFalse(repository.deleteById(saved.getId()));
        assertFalse(repository.deleteById(null));
    }

    private static Customer customer(String name) {
        Customer customer = new Customer();
        customer.setName(name);
        customer.setEmail(name.toLowerCase() + "@example.com");
        return customer;
    }
}
