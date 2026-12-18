package example.api.core.mapper;

import example.api.common.dto.CustomerDto;
import example.api.core.entity.Customer;
import org.springframework.stereotype.Component;

/**
 * Converts between customer entities and DTOs.
 */
@Component
public class CustomerMapper {

    /**
     * Converts an entity to a DTO.
     *
     * @param customer the entity, may be null
     * @return the DTO, or null
     */
    public CustomerDto toDto(Customer customer) {
        if (customer == null) {
            return null;
        }
        return new CustomerDto(customer.getId(), customer.getName(), customer.getEmail(), customer.getCreatedAt());
    }

    /**
     * Converts a DTO to an entity.
     *
     * @param dto the DTO, may be null
     * @return the entity, or null
     */
    public Customer toEntity(CustomerDto dto) {
        if (dto == null) {
            return null;
        }
        Customer customer = new Customer();
        customer.setId(dto.getId());
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setCreatedAt(dto.getCreatedAt());
        return customer;
    }
}
