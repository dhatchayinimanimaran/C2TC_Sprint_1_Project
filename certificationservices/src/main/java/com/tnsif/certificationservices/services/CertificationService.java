package com.tnsif.certificationservices.services;

import java.util.List;
import com.tnsif.certificationservices.entities.Certification;

public interface CertificationService {
    Certification addCertification(Certification certification);  // Create
    List<Certification> getAllCertifications();                   // Read All
    Certification getCertificationById(Long id);                  // Read by ID
    Certification updateCertification(Long id, Certification certification); // Update
    void deleteCertification(Long id);                            // Delete
}

