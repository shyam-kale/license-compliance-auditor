package com.itaudit.compliance.service;

import com.itaudit.compliance.model.SoftwareAsset;
import com.itaudit.compliance.repository.SoftwareAssetRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class SoftwareAssetService {

    private final SoftwareAssetRepository repository;

    public SoftwareAssetService(SoftwareAssetRepository repository) {
        this.repository = repository;
    }

    public List<SoftwareAsset> findAll() {
        return repository.findAll();
    }

    public SoftwareAsset findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Software asset not found: " + id));
    }

    public SoftwareAsset create(SoftwareAsset asset) {
        return repository.save(asset);
    }

    public SoftwareAsset update(Long id, SoftwareAsset updated) {
        SoftwareAsset existing = findById(id);
        existing.setName(updated.getName());
        existing.setVendor(updated.getVendor());
        existing.setLicenseType(updated.getLicenseType());
        existing.setUsageContext(updated.getUsageContext());
        existing.setSeatCount(updated.getSeatCount());
        existing.setAnnualCost(updated.getAnnualCost());
        existing.setRenewalDate(updated.getRenewalDate());
        existing.setOwningDepartment(updated.getOwningDepartment());
        existing.setRequestedBy(updated.getRequestedBy());
        existing.setNotes(updated.getNotes());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    /**
     * Assets renewing within the given number of days from today.
     * Used both by the REST API and the scheduled reminder job.
     */
    public List<SoftwareAsset> findUpcomingRenewals(int withinDays) {
        LocalDate today = LocalDate.now();
        return repository.findByRenewalDateBetween(today, today.plusDays(withinDays));
    }
}
