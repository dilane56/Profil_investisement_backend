package com.cbcbourse.profilinvestisement.service;

import com.cbcbourse.profilinvestisement.dto.profilinvestiseur.ProfilInvestisseurRequest;
import com.cbcbourse.profilinvestisement.dto.profilinvestiseur.ProfilInvestisseurResponse;
import com.cbcbourse.profilinvestisement.exception.ResourceNotFoundException;
import com.cbcbourse.profilinvestisement.mapper.ProfilInvestisseurMapper;
import com.cbcbourse.profilinvestisement.model.ProfilInvestisseur;
import com.cbcbourse.profilinvestisement.repository.ProfilInvestisseurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProfilInvestisseurService {

    private final ProfilInvestisseurRepository profilRepository;
    private final ProfilInvestisseurMapper profilMapper;
    private final ClientService clientService;
    private final ScoringService scoringService;

    public List<ProfilInvestisseurResponse> findByClient(Long clientId) {
        return profilRepository.findByClientId(clientId).stream()
                .map(profilMapper::toResponse)
                .toList();
    }

    public ProfilInvestisseurResponse findDernierProfilByClient(Long clientId) {
        return profilRepository.findTopByClientIdOrderByDateCreationDesc(clientId)
                .map(profilMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Aucun profil trouvé pour le client : " + clientId));
    }

    public ProfilInvestisseurResponse findById(Long id) {
        return profilMapper.toResponse(getProfilOrThrow(id));
    }

    @Transactional
    public ProfilInvestisseurResponse create(ProfilInvestisseurRequest request) {
        ProfilInvestisseur profil = profilMapper.toEntity(request);
        profil.setClient(clientService.getClientOrThrow(request.getClientId()));

        int score = scoringService.calculerScore(profil);
        profil.setScoreTotal(score);
        profil.setProfilResultat(scoringService.determinerProfil(score));

        return profilMapper.toResponse(profilRepository.save(profil));
    }

    @Transactional
    public void delete(Long id) {
        if (!profilRepository.existsById(id))
            throw new ResourceNotFoundException("Profil introuvable avec l'id : " + id);
        profilRepository.deleteById(id);
    }

    private ProfilInvestisseur getProfilOrThrow(Long id) {
        return profilRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profil introuvable avec l'id : " + id));
    }
}
