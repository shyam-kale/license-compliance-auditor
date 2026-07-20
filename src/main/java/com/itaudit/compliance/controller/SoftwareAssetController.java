package com.itaudit.compliance.controller;

import com.itaudit.compliance.model.SoftwareAsset;
import com.itaudit.compliance.service.SoftwareAssetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
public class SoftwareAssetController {

    private final SoftwareAssetService service;

    public SoftwareAssetController(SoftwareAssetService service) {
        this.service = service;
    }

    @GetMapping
    public List<SoftwareAsset> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public SoftwareAsset getOne(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SoftwareAsset create(@Valid @RequestBody SoftwareAsset asset) {
        return service.create(asset);
    }

    @PutMapping("/{id}")
    public SoftwareAsset update(@PathVariable Long id, @Valid @RequestBody SoftwareAsset asset) {
        return service.update(id, asset);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/renewals/upcoming")
    public List<SoftwareAsset> getUpcomingRenewals(
            @RequestParam(defaultValue = "30") int withinDays) {
        return service.findUpcomingRenewals(withinDays);
    }

    @ExceptionHandler(java.util.NoSuchElementException.class)
    public ResponseEntity<String> handleNotFound(java.util.NoSuchElementException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
