package example.api.core.repository;

import example.api.core.entity.Customer;

import java.util.List;
import java.util.Optional;

/**
 * Storage for customers.
 */
public interface CustomerRepository {

    /**
     * Stores a customer, giving it an id when it has none.
     *
     * @param customer the customer
     * @return the stored customer
     */
    public Customer save(Customer customer);

    /**
     * Finds a customer by id.
     *
     * @param id the id
     * @return the customer, if stored
     */
    public Optional<Customer> findById(Long id);

    /**
     * Lists all customers, ordered by id.
     *
     * @return the customers
     */
    public List<Customer> findAll();

    /**
     * Deletes a customer.
     *
     * @param id the id
     * @return true if a customer was deleted
     */
    public boolean deleteById(Long id);
}
