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

import com.LegalCase.LegalCase.modules.lookup.dto.DefendantTypeDto;
import com.LegalCase.LegalCase.modules.lookup.service.DefendantTypeService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/defendant-type")
public class DefendantTypeController {

    private DefendantTypeService defendantTypeService;

    @GetMapping
    public ResponseEntity<?> getAll(@RequestParam(value = "arabicName", required = false) String arabicName) {
        return ResponseEntity.ok(defendantTypeService.getAll(arabicName));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(defendantTypeService.getById(id));
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody DefendantTypeDto dto) {
        DefendantTypeDto saved = defendantTypeService.save(dto);
        return ResponseEntity.created(URI.create("/defendant-type/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody DefendantTypeDto dto) {
        defendantTypeService.update(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        defendantTypeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
