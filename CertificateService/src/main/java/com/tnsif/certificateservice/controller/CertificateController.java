package com.tnsif.certificateservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.tnsif.certificateservice.entity.Certificate;
import com.tnsif.certificateservice.service.CertificateService;
import jakarta.persistence.NoResultException;

@RestController
@RequestMapping("/certificate")
public class CertificateController {

    @Autowired
    private CertificateService service;

    @GetMapping
    public List<Certificate> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Certificate> get(@PathVariable int id) {
        try {
            Certificate cert = service.get(id);
            if (cert == null)
                throw new NoResultException();
            return new ResponseEntity<>(cert, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public void add(@RequestBody Certificate newCertificate) {
        service.save(newCertificate);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Certificate> update(@PathVariable int id, @RequestBody Certificate updatedCert) {
        try {
            Certificate existingCert = service.get(id);
            if (existingCert == null)
                throw new NoResultException();

            existingCert.setStudentName(updatedCert.getStudentName());
            existingCert.setCourseName(updatedCert.getCourseName());
            existingCert.setIssueDate(updatedCert.getIssueDate());
            existingCert.setExpiryDate(updatedCert.getExpiryDate());
            existingCert.setGrade(updatedCert.getGrade());
            existingCert.setInstitutionName(updatedCert.getInstitutionName());

            service.update(existingCert);
            return new ResponseEntity<>(existingCert, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}
