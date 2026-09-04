package com.cbcbourse.profilinvestisement.repository;

import com.cbcbourse.profilinvestisement.enums.ProfilType;
import com.cbcbourse.profilinvestisement.model.ProfilInvestisseur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProfilInvestisseurRepository extends JpaRepository<ProfilInvestisseur, Long> {

    List<ProfilInvestisseur> findByClientId(Long clientId);

    // Dernier profil évalué pour un client
    Optional<ProfilInvestisseur> findTopByClientIdOrderByDateCreationDesc(Long clientId);

    List<ProfilInvestisseur> findByProfilResultat(ProfilType profilResultat);
}
