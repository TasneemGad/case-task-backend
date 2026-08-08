package com.LegalCase.LegalCase.modules.LegalCase.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.LegalCase.LegalCase.modules.LegalCase.dto.LegalCaseDto;
import com.LegalCase.LegalCase.modules.LegalCase.service.LegalCaseService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/LegalCase")
public class LegalCaseController {

    @Autowired
    private LegalCaseService LegalCaseService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(LegalCaseService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(LegalCaseService.getById(id));
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody LegalCaseDto dto) {
        LegalCaseDto LegalCaseDto = LegalCaseService.save(dto);
        return ResponseEntity.created(URI.create("/products/" + LegalCaseDto.getId())).body(LegalCaseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        LegalCaseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
