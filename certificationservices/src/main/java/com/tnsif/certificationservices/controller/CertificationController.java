package com.tnsif.certificationservices.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tnsif.certificationservices.entities.Certification;
import com.tnsif.certificationservices.services.CertificationService;

@RestController
@RequestMapping("/api/certifications")
public class CertificationController {

    @Autowired
    private CertificationService service;

    // 1️⃣ Create
    @PostMapping
    public ResponseEntity<Certification> addCertification(@RequestBody Certification certification) {
        return new ResponseEntity<>(service.addCertification(certification), HttpStatus.CREATED);
    }

    // 2️⃣ Read All
    @GetMapping
    public List<Certification> getAllCertifications() {
        return service.getAllCertifications();
    }

    // 3️⃣ Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<Certification> getCertificationById(@PathVariable Long id) {
        Certification cert = service.getCertificationById(id);
        return cert != null ? ResponseEntity.ok(cert) : ResponseEntity.notFound().build();
    }

    // 4️⃣ Update
    @PutMapping("/{id}")
    public ResponseEntity<Certification> updateCertification(@PathVariable Long id, @RequestBody Certification certification) {
        Certification updated = service.updateCertification(id, certification);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    // 5️⃣ Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCertification(@PathVariable Long id) {
        service.deleteCertification(id);
        return ResponseEntity.ok("Certification deleted successfully!");
    }
}

