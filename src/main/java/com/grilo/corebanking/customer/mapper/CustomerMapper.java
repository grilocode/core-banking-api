package com.grilo.corebanking.customer.mapper;

import com.grilo.corebanking.customer.dto.request.CustomerRequestDTO;
import com.grilo.corebanking.customer.dto.response.CustomerResponseDTO;
import com.grilo.corebanking.customer.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {

    public CustomerResponseDTO toDTO(Customer customer) {
        return new CustomerResponseDTO(
                customer.getId(),
                customer.getName(),
                customer.getPhone(),
                customer.getEmail(),
                customer.getBirthDate(),
                customer.getCreated()
        );
    }

    public Customer toEntity(CustomerRequestDTO customerRequestDTO) {
        return Customer.builder()
                .name(customerRequestDTO.name())
                .cpf(customerRequestDTO.cpf())
                .phone(customerRequestDTO.phone())
                .email(customerRequestDTO.email())
                .birthDate(customerRequestDTO.birthDate())
                .build();
    }
}
