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

import com.LegalCase.LegalCase.modules.lookup.dto.CourtTypeDto;
import com.LegalCase.LegalCase.modules.lookup.service.CourtTypeService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/court-type")
public class CourtTypeController {

    private CourtTypeService courtTypeService;

    @GetMapping
    public ResponseEntity<?> getAll(@RequestParam(value = "arabicName", required = false) String arabicName) {
        return ResponseEntity.ok(courtTypeService.getAll(arabicName));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(courtTypeService.getById(id));
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody CourtTypeDto dto) {
        CourtTypeDto saved = courtTypeService.save(dto);
        return ResponseEntity.created(URI.create("/court-type/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody CourtTypeDto dto) {
        courtTypeService.update(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        courtTypeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
