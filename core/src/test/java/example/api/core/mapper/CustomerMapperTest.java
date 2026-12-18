package example.api.core.mapper;

import example.api.common.dto.CustomerDto;
import example.api.core.entity.Customer;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class CustomerMapperTest {

    private final CustomerMapper mapper = new CustomerMapper();

    @Test
    void roundTripKeepsAllFields() {
        Date created = new Date(1000);
        CustomerDto dto = new CustomerDto(3L, "Ada", "ada@example.com", created);
        Customer entity = mapper.toEntity(dto);
        assertEquals(3L, entity.getId());
        assertEquals("Ada", entity.getName());
        assertEquals("ada@example.com", entity.getEmail());
        assertEquals(created, entity.getCreatedAt());
        assertEquals(dto, mapper.toDto(entity));
    }

    @Test
    void nullStaysNull() {
        assertNull(mapper.toDto(null));
        assertNull(mapper.toEntity(null));
    }
}
