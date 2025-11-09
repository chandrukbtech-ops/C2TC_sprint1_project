package com.tnsif.certificateservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tnsif.certificateservice.repository.CertificateRepository;
import com.tnsif.certificateservice.entity.Certificate;
import java.util.List;
import java.util.Optional;

@Service
public class CertificateService {

    @Autowired
    private CertificateRepository repo;

    public List<Certificate> getAll() {
        return repo.findAll();
    }

    public Certificate get(int id) {
        Optional<Certificate> cert = repo.findById(id);
        return cert.orElse(null);
    }

    public void save(Certificate certificate) {
        repo.save(certificate);
    }

    public void update(Certificate certificate) {
        repo.save(certificate);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}
