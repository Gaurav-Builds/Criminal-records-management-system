package com.criminalmanagement.service;

import com.criminalmanagement.entity.FirEntity;
import com.criminalmanagement.entity.CriminalEntity;
import com.criminalmanagement.repository.CriminalRepository;
import com.criminalmanagement.repository.FirRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FirService {
    private final FirRepository firRepository;
    private final CriminalRepository criminalRepository;

    public FirService(FirRepository firRepository, CriminalRepository criminalRepository) {
        this.firRepository = firRepository;
        this.criminalRepository = criminalRepository;
    }

    public FirEntity createFir(FirEntity fir) {
        CriminalEntity criminal = fir.getCriminal();
        if (criminal != null) {
            criminalRepository.save(criminal);
        }
        return firRepository.save(fir);
    }

    public List<FirEntity> getAllFirs() {
        return firRepository.findAll();
    }

    public FirEntity getFir(String firNo) {
        return firRepository.findById(firNo).orElse(null);
    }

    public FirEntity updateFir(FirEntity fir) {
        return firRepository.save(fir);
    }

    public void deleteFir(String firNo) {
        firRepository.deleteById(firNo);
    }
}
