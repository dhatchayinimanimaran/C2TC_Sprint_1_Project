package com.tnsif.certificationservices.services;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tnsif.certificationservices.entities.Certification;
import com.tnsif.certificationservices.repository.CertificationRepository;

@Service
public class CertificationServiceImpl implements CertificationService {

    @Autowired
    private CertificationRepository repository;

    @Override
    public Certification addCertification(Certification certification) {
        return repository.save(certification);
    }

    @Override
    public List<Certification> getAllCertifications() {
        return repository.findAll();
    }

    @Override
    public Certification getCertificationById(Long id) {
        Optional<Certification> optional = repository.findById(id);
        return optional.orElse(null);
    }

    @Override
    public Certification updateCertification(Long id, Certification certification) {
        Certification existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setCertificateName(certification.getCertificateName());
            existing.setDescription(certification.getDescription());
            existing.setIssuingAuthority(certification.getIssuingAuthority());
            existing.setIssueDate(certification.getIssueDate());
            existing.setExpiryDate(certification.getExpiryDate());
            existing.setCertificateUrl(certification.getCertificateUrl());
            existing.setStudentName(certification.getStudentName());
            return repository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteCertification(Long id) {
        repository.deleteById(id);
    }
}
