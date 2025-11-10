package com.tnsif.certificationservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.certificationservices.entities.Certification;

public interface CertificationRepository extends JpaRepository<Certification, Long> {
}

