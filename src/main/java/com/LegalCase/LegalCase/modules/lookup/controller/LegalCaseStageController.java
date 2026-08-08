package com.LegalCase.LegalCase.modules.lookup.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.LegalCase.LegalCase.modules.lookup.dto.LegalCaseStageDto;
import com.LegalCase.LegalCase.modules.lookup.service.LegalCaseStageService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/legal-case-stage")
public class LegalCaseStageController {

    private LegalCaseStageService legalCaseStageService;

    @GetMapping
    public ResponseEntity<?> getAll(@RequestParam(value = "arabicName", required = false) String arabicName) {
        return ResponseEntity.ok(legalCaseStageService.getAll(arabicName));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(legalCaseStageService.getById(id));
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody LegalCaseStageDto dto) {
        LegalCaseStageDto saved = legalCaseStageService.save(dto);
        return ResponseEntity.created(URI.create("/legal-case-stage/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody LegalCaseStageDto dto) {
        legalCaseStageService.update(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        legalCaseStageService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
