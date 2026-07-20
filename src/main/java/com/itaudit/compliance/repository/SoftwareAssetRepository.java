package com.itaudit.compliance.repository;

import com.itaudit.compliance.model.SoftwareAsset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SoftwareAssetRepository extends JpaRepository<SoftwareAsset, Long> {

    List<SoftwareAsset> findByOwningDepartmentIgnoreCase(String department);

    List<SoftwareAsset> findByRenewalDateBetween(LocalDate start, LocalDate end);

    List<SoftwareAsset> findByNameContainingIgnoreCase(String name);
}
