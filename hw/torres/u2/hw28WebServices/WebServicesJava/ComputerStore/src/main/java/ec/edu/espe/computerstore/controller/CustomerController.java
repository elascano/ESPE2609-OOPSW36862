package ec.edu.espe.computerstore.controller;

import ec.edu.espe.computerstore.model.Customer;
import ec.edu.espe.computerstore.repository.CustomerRepository;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
@RestController
@RequestMapping("/computerstore/customers")
public class CustomerController {

    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Customer> getCustomers() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable("id") Integer id) {
        return findCustomer(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer addCustomer(@RequestBody Customer customer) {
        validate(customer);
        if (customer.getCustomerId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The id is required");
        }
        if (repository.findFirstByCustomerId(customer.getCustomerId()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "There is already a customer with that id");
        }
        return repository.save(customer);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable("id") Integer id, @RequestBody Customer data) {
        validate(data);
        Customer customer = findCustomer(id);
        customer.setName(data.getName());
        customer.setAge(data.getAge());
        customer.setMoneySpent(data.getMoneySpent());
        return repository.save(customer);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> deleteCustomer(@PathVariable("id") Integer id) {
        repository.delete(findCustomer(id));
        return Map.of("message", "Customer deleted");
    }

    private Customer findCustomer(Integer id) {
        return repository.findFirstByCustomerId(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
    }

    private void validate(Customer customer) {
        if (customer.getName() == null || customer.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The name is required");
        }
        if (customer.getMoneySpent() < 0 || (customer.getAge() != null && customer.getAge() < 0)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Age and moneySpent can not be negative");
        }
    }
}
