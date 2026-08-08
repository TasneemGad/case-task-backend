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

import com.LegalCase.LegalCase.modules.lookup.dto.CourtDto;
import com.LegalCase.LegalCase.modules.lookup.service.CourtService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/court")
public class CourtController {

    private CourtService courtService;

    @GetMapping
    public ResponseEntity<?> getAll(@RequestParam(value = "arabicName", required = false) String arabicName) {
        return ResponseEntity.ok(courtService.getAll(arabicName));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(courtService.getById(id));
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody CourtDto dto) {
        CourtDto saved = courtService.save(dto);
        return ResponseEntity.created(URI.create("/court/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody CourtDto dto) {
        courtService.update(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        courtService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
