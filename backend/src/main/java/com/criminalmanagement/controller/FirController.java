package com.criminalmanagement.controller;

import com.criminalmanagement.entity.FirEntity;
import com.criminalmanagement.service.FirService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/firs")
public class FirController {
    private final FirService firService;

    public FirController(FirService firService) {
        this.firService = firService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','OPERATOR')")
    @PostMapping
    public ResponseEntity<FirEntity> createFir(@RequestBody FirEntity fir) {
        return ResponseEntity.ok(firService.createFir(fir));
    }

    @PreAuthorize("hasAnyRole('ADMIN','OPERATOR')")
    @GetMapping
    public ResponseEntity<List<FirEntity>> getAllFirs() {
        return ResponseEntity.ok(firService.getAllFirs());
    }

    @PreAuthorize("hasAnyRole('ADMIN','OPERATOR')")
    @GetMapping("/{firNo}")
    public ResponseEntity<FirEntity> getFir(@PathVariable String firNo) {
        return ResponseEntity.ok(firService.getFir(firNo));
    }

    @PreAuthorize("hasAnyRole('ADMIN','OPERATOR')")
    @PutMapping("/{firNo}")
    public ResponseEntity<FirEntity> updateFir(@PathVariable String firNo, @RequestBody FirEntity fir) {
        fir.setFirNo(firNo);
        return ResponseEntity.ok(firService.updateFir(fir));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{firNo}")
    public ResponseEntity<Void> deleteFir(@PathVariable String firNo) {
        firService.deleteFir(firNo);
        return ResponseEntity.noContent().build();
    }
}
