package com.cbcbourse.profilinvestisement.controller;

import com.cbcbourse.profilinvestisement.dto.profilinvestiseur.ProfilInvestisseurRequest;
import com.cbcbourse.profilinvestisement.dto.profilinvestiseur.ProfilInvestisseurResponse;
import com.cbcbourse.profilinvestisement.service.ProfilInvestisseurService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profils")
@RequiredArgsConstructor
public class ProfilInvestisseurController {

    private final ProfilInvestisseurService profilService;

    @GetMapping("/{id}")
    public ResponseEntity<ProfilInvestisseurResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(profilService.findById(id));
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<ProfilInvestisseurResponse>> findByClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(profilService.findByClient(clientId));
    }

    @GetMapping("/client/{clientId}/dernier")
    public ResponseEntity<ProfilInvestisseurResponse> findDernierProfil(@PathVariable Long clientId) {
        return ResponseEntity.ok(profilService.findDernierProfilByClient(clientId));
    }

    @PostMapping
    public ResponseEntity<ProfilInvestisseurResponse> create(@Valid @RequestBody ProfilInvestisseurRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(profilService.create(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        profilService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
