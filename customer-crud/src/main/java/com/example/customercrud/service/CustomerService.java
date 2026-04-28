package com.example.customercrud.service;

import com.example.customercrud.exception.ResourceNotFoundException;
import com.example.customercrud.exception.BusinessException;
import com.example.customercrud.model.Customer;
import com.example.customercrud.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Customer findById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado com id: " + id));
    }

    public List<Customer> findByName(String name) {
        return customerRepository.findByNameContainingIgnoreCase(name);
    }

    @Transactional
    public Customer create(Customer customer) {
        if (customerRepository.existsByEmail(customer.getEmail())) {
            throw new BusinessException("Já existe um cliente com este e-mail: " + customer.getEmail());
        }
        if (customerRepository.existsByCpf(customer.getCpf())) {
            throw new BusinessException("Já existe um cliente com este CPF: " + customer.getCpf());
        }
        return customerRepository.save(customer);
    }

    @Transactional
    public Customer update(Long id, Customer customerData) {
        Customer existing = findById(id);

        // Verifica duplicidade de e-mail (ignora o próprio cliente)
        customerRepository.findByEmail(customerData.getEmail())
                .filter(c -> !c.getId().equals(id))
                .ifPresent(c -> { throw new BusinessException("E-mail já está em uso por outro cliente."); });

        // Verifica duplicidade de CPF (ignora o próprio cliente)
        customerRepository.findByCpf(customerData.getCpf())
                .filter(c -> !c.getId().equals(id))
                .ifPresent(c -> { throw new BusinessException("CPF já está em uso por outro cliente."); });

        existing.setName(customerData.getName());
        existing.setEmail(customerData.getEmail());
        existing.setPhone(customerData.getPhone());
        existing.setCpf(customerData.getCpf());
        existing.setAddress(customerData.getAddress());

        return customerRepository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        Customer customer = findById(id);
        customerRepository.delete(customer);
    }
}
