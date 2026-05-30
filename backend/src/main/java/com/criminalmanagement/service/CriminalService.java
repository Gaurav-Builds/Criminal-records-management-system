package com.criminalmanagement.service;

import com.criminalmanagement.entity.CriminalEntity;
import com.criminalmanagement.repository.CriminalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CriminalService {
    private final CriminalRepository criminalRepository;

    public CriminalService(CriminalRepository criminalRepository) {
        this.criminalRepository = criminalRepository;
    }

    public CriminalEntity createCriminal(CriminalEntity criminal) {
        return criminalRepository.save(criminal);
    }

    public List<CriminalEntity> getAllCriminals() {
        return criminalRepository.findAll();
    }

    public CriminalEntity getCriminal(String criminalNo) {
        return criminalRepository.findById(criminalNo).orElse(null);
    }

    public CriminalEntity updateCriminal(CriminalEntity criminal) {
        return criminalRepository.save(criminal);
    }

    public void deleteCriminal(String criminalNo) {
        criminalRepository.deleteById(criminalNo);
    }
}
