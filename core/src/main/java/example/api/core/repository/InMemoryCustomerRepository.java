package example.api.core.repository;

import example.api.core.entity.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Keeps customers in memory. Data is lost when the application stops.
 */
@Repository
public class InMemoryCustomerRepository implements CustomerRepository {

    private final Map<Long, Customer> customers = new ConcurrentHashMap<>();

    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Customer save(Customer customer) {
        if (customer.getId() == null) {
            customer.setId(sequence.incrementAndGet());
        }
        customers.put(customer.getId(), customer);
        return customer;
    }

    @Override
    public Optional<Customer> findById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(customers.get(id));
    }

    @Override
    public List<Customer> findAll() {
        List<Customer> all = new ArrayList<>(customers.values());
        all.sort(Comparator.comparing(Customer::getId));
        return all;
    }

    @Override
    public boolean deleteById(Long id) {
        return id != null && customers.remove(id) != null;
    }
}
