package com.criminalmanagement.controller;

import com.criminalmanagement.entity.CriminalEntity;
import com.criminalmanagement.service.CriminalService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/criminals")
public class CriminalController {
    private final CriminalService criminalService;

    public CriminalController(CriminalService criminalService) {
        this.criminalService = criminalService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','OPERATOR')")
    @PostMapping
    public ResponseEntity<CriminalEntity> createCriminal(@RequestBody CriminalEntity criminal) {
        return ResponseEntity.ok(criminalService.createCriminal(criminal));
    }

    @PreAuthorize("hasAnyRole('ADMIN','OPERATOR')")
    @GetMapping
    public ResponseEntity<List<CriminalEntity>> getAllCriminals() {
        return ResponseEntity.ok(criminalService.getAllCriminals());
    }

    @PreAuthorize("hasAnyRole('ADMIN','OPERATOR')")
    @GetMapping("/{criminalNo}")
    public ResponseEntity<CriminalEntity> getCriminal(@PathVariable String criminalNo) {
        return ResponseEntity.ok(criminalService.getCriminal(criminalNo));
    }

    @PreAuthorize("hasAnyRole('ADMIN','OPERATOR')")
    @PutMapping("/{criminalNo}")
    public ResponseEntity<CriminalEntity> updateCriminal(@PathVariable String criminalNo, @RequestBody CriminalEntity criminal) {
        criminal.setCriminalNo(criminalNo);
        return ResponseEntity.ok(criminalService.updateCriminal(criminal));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{criminalNo}")
    public ResponseEntity<Void> deleteCriminal(@PathVariable String criminalNo) {
        criminalService.deleteCriminal(criminalNo);
        return ResponseEntity.noContent().build();
    }
}
