package com.info.customer.services;
import com.info.customer.dto.CustomerDto;
import com.info.customer.entity.Address;
import com.info.customer.entity.Customers;
import com.info.customer.exception.UserAlreadyExist;
import com.info.customer.pojo.AddressDto;
import com.info.customer.pojo.CustomerPojo;
import com.info.customer.repo.CustomerRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CustomerService {
    private static Logger logger = LoggerFactory.getLogger(CustomerService.class);

    @Autowired
    private CustomerRepo customerRepo;

    private Customers setCustomer(CustomerPojo customerPojo){
        Customers customers = new Customers(customerPojo.getName(), customerPojo.getMobile(), customerPojo.getGender(), customerPojo.getAddress());
        customers.getAddress().setCustomers(customers);
        return customers;
    }

    private CustomerDto getCustomer(Customers customers){
        AddressDto addressDto = new AddressDto(customers.getAddress().getDoor(), customers.getAddress().getStreet(),customers.getAddress().getArea(),customers.getAddress().getPin());
        return new CustomerDto(
                customers.getId(),
                customers.getName(),
                customers.getMobile(),
                customers.getGender(),
                addressDto
        );
    }


    public CustomerDto addNewCustomer(CustomerPojo customerPojo){
            logger.info("The new user section is reached");
            if(customerRepo.getByMobile(customerPojo.getMobile()).isEmpty()) {
                Customers customers = customerRepo.save(setCustomer(customerPojo));
                return getCustomer(customers);
            }
            throw new UserAlreadyExist("User Already Exist");
    }

    public Page<CustomerDto> getAllUsers(
            int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return customerRepo.findAll(pageable)
                .map(this::getCustomer);
    }


    public void deleteUser(Long id) {
        customerRepo.deleteById(id);
    }

    public CustomerPojo getUserForEdit(Long id) {

        Customers customer = customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        CustomerPojo pojo = new CustomerPojo();


        pojo.setId(customer.getId());

        pojo.setName(customer.getName());
        pojo.setMobile(customer.getMobile());
        pojo.setGender(customer.getGender());

        AddressDto addressDto = new AddressDto();

        if (customer.getAddress() != null) {
            addressDto.setArea(customer.getAddress().getArea());
            addressDto.setPin(customer.getAddress().getPin());
        }

        pojo.setAddress(customer.getAddress());

        return pojo;
    }


    public void saveOrUpdate(CustomerPojo customerPojo) {
        logger.info("The new user section is reached");
        customerRepo.save(setCustomer(customerPojo));
    }
}
