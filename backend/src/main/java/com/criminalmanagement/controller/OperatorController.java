package com.criminalmanagement.controller;

import com.criminalmanagement.entity.OperatorEntity;
import com.criminalmanagement.service.OperatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/operators")
public class OperatorController {
    private final OperatorService operatorService;

    public OperatorController(OperatorService operatorService) {
        this.operatorService = operatorService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<OperatorEntity> createOperator(@RequestBody OperatorEntity operator) {
        return ResponseEntity.ok(operatorService.createOperator(operator));
    }

    @PreAuthorize("hasAnyRole('ADMIN','OPERATOR')")
    @GetMapping
    public ResponseEntity<List<OperatorEntity>> getAllOperators() {
        return ResponseEntity.ok(operatorService.getAllOperators());
    }

    @PreAuthorize("hasAnyRole('ADMIN','OPERATOR')")
    @GetMapping("/{username}")
    public ResponseEntity<OperatorEntity> getOperator(@PathVariable String username) {
        return ResponseEntity.ok(operatorService.getOperator(username));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{username}")
    public ResponseEntity<OperatorEntity> updateOperator(@PathVariable String username, @RequestBody OperatorEntity operator) {
        operator.setUsername(username);
        return ResponseEntity.ok(operatorService.updateOperator(operator));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{username}")
    public ResponseEntity<Void> deleteOperator(@PathVariable String username) {
        operatorService.deleteOperator(username);
        return ResponseEntity.noContent().build();
    }
}
