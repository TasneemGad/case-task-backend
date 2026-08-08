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

import com.LegalCase.LegalCase.modules.lookup.dto.PlaintiffTypeDto;
import com.LegalCase.LegalCase.modules.lookup.service.PlaintiffTypeService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/plaintiff-type")
public class PlaintiffTypeController {

    private PlaintiffTypeService plaintiffTypeService;

    @GetMapping
    public ResponseEntity<?> getAll(@RequestParam(value = "arabicName", required = false) String arabicName) {
        return ResponseEntity.ok(plaintiffTypeService.getAll(arabicName));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(plaintiffTypeService.getById(id));
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody PlaintiffTypeDto dto) {
        PlaintiffTypeDto saved = plaintiffTypeService.save(dto);
        return ResponseEntity.created(URI.create("/plaintiff-type/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody PlaintiffTypeDto dto) {
        plaintiffTypeService.update(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        plaintiffTypeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
