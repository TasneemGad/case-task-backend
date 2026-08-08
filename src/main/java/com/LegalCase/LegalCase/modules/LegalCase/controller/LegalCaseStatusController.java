package com.LegalCase.LegalCase.modules.LegalCase.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.LegalCase.LegalCase.modules.LegalCase.service.LegalCaseStatusService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/legal-case-status")
public class LegalCaseStatusController {

    private LegalCaseStatusService LegalCaseStatusService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(LegalCaseStatusService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(LegalCaseStatusService.getById(id));
    }
}
