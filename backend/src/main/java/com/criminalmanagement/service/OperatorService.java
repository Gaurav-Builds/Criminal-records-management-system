package com.criminalmanagement.service;

import com.criminalmanagement.entity.OperatorEntity;
import com.criminalmanagement.repository.OperatorRepository;
import com.criminalmanagement.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OperatorService {
    private final OperatorRepository operatorRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public OperatorService(OperatorRepository operatorRepository,
                           UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.operatorRepository = operatorRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public OperatorEntity createOperator(OperatorEntity operator) {
        operator.setPassword(passwordEncoder.encode(operator.getPassword()));
        OperatorEntity saved = operatorRepository.save(operator);
        userRepository.save(new com.criminalmanagement.entity.UserEntity(operator.getUsername(), operator.getPassword(), "OPERATOR"));
        return saved;
    }

    public List<OperatorEntity> getAllOperators() {
        return operatorRepository.findAll();
    }

    public OperatorEntity getOperator(String username) {
        return operatorRepository.findById(username).orElse(null);
    }

    public OperatorEntity updateOperator(OperatorEntity operator) {
        return operatorRepository.save(operator);
    }

    public void deleteOperator(String username) {
        operatorRepository.deleteById(username);
        userRepository.deleteById(username);
    }
}
