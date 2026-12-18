package example.api.common.service;

import example.api.common.dto.CustomerDto;

import java.util.List;

/**
 * Customer operations offered to the web layer.
 */
public interface CustomerApi {

    /**
     * Creates a customer.
     *
     * @param customer the customer to create; its id is ignored
     * @return the stored customer with its new id
     */
    public CustomerDto create(CustomerDto customer);

    /**
     * Finds a customer by id.
     *
     * @param id the id
     * @return the customer
     */
    public CustomerDto findById(Long id);

    /**
     * Lists all customers, ordered by id.
     *
     * @return the customers
     */
    public List<CustomerDto> findAll();

    /**
     * Deletes a customer.
     *
     * @param id the id
     */
    public void delete(Long id);
}
