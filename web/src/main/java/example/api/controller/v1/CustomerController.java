package example.api.controller.v1;

import example.api.common.dto.CustomerDto;
import example.api.common.service.CustomerApi;
import example.mail.MailService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * The type Customer controller.
 */
@RestController
@RequestMapping("/v1/customer")
@Api(value = "Customer API")
public class CustomerController {

    /**
     * The Logger.
     */
    @Autowired
    private Logger logger;

    /**
     * The Mail service.
     */
    @Autowired
    private MailService mailService;

    /**
     * The customer operations.
     */
    @Autowired
    private CustomerApi customerApi;

    /**
     * Guest endpoint response entity.
     *
     * @return the response entity
     */
    @ApiOperation(value = "Test endpoint for guest", response = String.class)
    @GetMapping("/guest")
    public ResponseEntity<String> guestEndpoint() {
        logger.info("Entering in guest endpoint");

        // test mail library
        mailService.sendEmail(null, "content here");

        return ResponseEntity.ok("Hello from customer api - GUEST");
    }

    /**
     * Admin endpoint response entity.
     *
     * @return the response entity
     */
    @ApiOperation(value = "Test endpoint for admin", response = String.class)
    @GetMapping("/admin")
    public ResponseEntity<String> adminEndpoint() {
        logger.info("Entering in admin endpoint");
        return ResponseEntity.ok("Hello from customer api - ADMIN");
    }

    /**
     * Lists all customers.
     *
     * @return the customers
     */
    @ApiOperation(value = "List customers", response = CustomerDto.class, responseContainer = "List")
    @GetMapping("/guest/customers")
    public List<CustomerDto> listCustomers() {
        return customerApi.findAll();
    }

    /**
     * Gets one customer.
     *
     * @param id the customer id
     * @return the customer
     */
    @ApiOperation(value = "Get a customer", response = CustomerDto.class)
    @GetMapping("/guest/customers/{id}")
    public CustomerDto getCustomer(@PathVariable Long id) {
        return customerApi.findById(id);
    }

    /**
     * Creates a customer and sends a welcome email.
     *
     * @param customer the customer to create
     * @return the created customer
     */
    @ApiOperation(value = "Create a customer", response = CustomerDto.class)
    @PostMapping("/admin/customers")
    public ResponseEntity<CustomerDto> createCustomer(@RequestBody CustomerDto customer) {
        CustomerDto created = customerApi.create(customer);
        String subject = ("Welcome " + created.getName());
        mailService.sendEmail(subject, "Your customer id is " + created.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Deletes a customer.
     *
     * @param id the customer id
     * @return an empty response
     */
    @ApiOperation(value = "Delete a customer")
    @DeleteMapping("/admin/customers/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        customerApi.delete(id);
        return ResponseEntity.noContent().build();
    }

}
