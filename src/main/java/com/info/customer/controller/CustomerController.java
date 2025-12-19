package com.info.customer.controller;


import com.info.customer.dto.CustomerDto;
import com.info.customer.entity.Address;
import com.info.customer.pojo.CustomerPojo;
import com.info.customer.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/api")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/register")
    public String showPage(Model model) {
        CustomerPojo pojo = new CustomerPojo();
        pojo.setAddress(new Address());
        model.addAttribute("customerPojo", pojo);
        return "newuser";
    }

    @PostMapping("/register")
    public String submitForm(@ModelAttribute CustomerPojo customerPojo, Model model) {

        customerService.addNewCustomer(customerPojo);
        model.addAttribute("success", "Customer added successfully");
        return "newuser";
    }

    @PostMapping("/saveUser")
    public String saveUser(@ModelAttribute CustomerPojo customerPojo,
                           RedirectAttributes redirectAttributes) {

        customerService.saveOrUpdate(customerPojo);
        redirectAttributes.addFlashAttribute("success", "Customer saved successfully");

        return "redirect:/api/getUsers";
    }


    @GetMapping("/getUsers")
    public String getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction,
            Model model) {

        Page<CustomerDto> users =
                customerService.getAllUsers(page, size, sortBy, direction);

        model.addAttribute("users", users.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", users.getTotalPages());
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);

        return "alluser";
    }

    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Long id){
        customerService.deleteUser(id);
        return "redirect:/api/getUsers";
    }

    @GetMapping("/editUser/{id}")
    public String showEditPage(@PathVariable Long id, Model model) {

        CustomerPojo customerPojo = customerService.getUserForEdit(id);
        model.addAttribute("customerPojo", customerPojo);

        return "newuser";   // same form page
    }



}
