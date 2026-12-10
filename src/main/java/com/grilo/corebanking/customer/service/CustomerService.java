package com.grilo.corebanking.customer.service;

import com.grilo.corebanking.customer.dto.request.CustomerRequestDTO;
import com.grilo.corebanking.customer.dto.response.CustomerResponseDTO;
import com.grilo.corebanking.customer.entity.Customer;
import com.grilo.corebanking.customer.exception.CustomerNotFoundException;
import com.grilo.corebanking.customer.mapper.CustomerMapper;
import com.grilo.corebanking.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public CustomerService(
            CustomerRepository customerRepository,
            CustomerMapper customerMapper
    ) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    public CustomerResponseDTO findById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
        
        return customerMapper.toDTO(customer);
    }

    public List<CustomerResponseDTO> findAll() {
        return customerRepository.findAll()
                .stream()
                .map(customerMapper::toDTO)
                .toList();
    }

    public CustomerResponseDTO save(CustomerRequestDTO customerRequestDTO) {
        Customer customer = customerMapper.toEntity(customerRequestDTO);

        customer = customerRepository.save(customer);

        return customerMapper.toDTO(customer);
    }

    public void deleteById(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new CustomerNotFoundException(id);
        }

        customerRepository.deleteById(id);
    }
}
