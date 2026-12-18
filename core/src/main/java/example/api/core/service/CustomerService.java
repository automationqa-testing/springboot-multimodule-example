package example.api.core.service;

import example.api.common.dto.CustomerDto;
import example.api.common.exception.CustomerNotFoundException;
import example.api.common.exception.InvalidCustomerException;
import example.api.common.service.CustomerApi;
import example.api.common.util.EmailValidator;
import example.api.common.util.Names;
import example.api.core.entity.Customer;
import example.api.core.mapper.CustomerMapper;
import example.api.core.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

/**
 * Customer business rules.
 */
@Service
public class CustomerService implements CustomerApi {

    private final CustomerRepository repository;

    private final CustomerMapper mapper;

    /**
     * Creates the service.
     *
     * @param repository the customer storage
     * @param mapper     the entity/DTO mapper
     */
    public CustomerService(CustomerRepository repository, CustomerMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public CustomerDto create(CustomerDto customer) {
        if (customer == null) {
            throw new InvalidCustomerException("customer", "is required");
        }
        String name = Names.normalize(customer.getName());
        if (name == null) {
            throw new InvalidCustomerException("name", "is required");
        }
        String email = customer.getEmail() == null ? null : customer.getEmail().trim().toLowerCase(Locale.ROOT);
        if (!EmailValidator.isValid(email)) {
            throw new InvalidCustomerException("email", "is not a valid email address");
        }
        boolean emailTaken = repository.findAll().stream()
                .anyMatch(existing -> existing.getEmail().equals(email));
        if (emailTaken) {
            throw new InvalidCustomerException("email", "is already used by another customer");
        }

        Customer entity = new Customer();
        entity.setName(name);
        entity.setEmail(email);
        entity.setCreatedAt(new Date());
        return mapper.toDto(repository.save(entity));
    }

    @Override
    public CustomerDto findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    @Override
    public List<CustomerDto> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new CustomerNotFoundException(id);
        }
    }
}
