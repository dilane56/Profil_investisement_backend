package com.cbcbourse.profilinvestisement.config;

import com.cbcbourse.profilinvestisement.enums.Role;
import com.cbcbourse.profilinvestisement.model.Utilisateur;
import com.cbcbourse.profilinvestisement.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements ApplicationRunner {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${admin.email:admin@cbcbourse.com}")
    private String adminEmail;

    @Value("${admin.password:Admin@1234}")
    private String adminPassword;

    @Value("${admin.nom:Administrateur}")
    private String adminNom;

    @Override
    public void run(ApplicationArguments args) {
        if (!utilisateurRepository.existsByEmail(adminEmail)) {
            Utilisateur admin = new Utilisateur();
            admin.setNom(adminNom);
            admin.setEmail(adminEmail);
            admin.setMotDePasse(passwordEncoder.encode(adminPassword));
            admin.setRole(Role.ADMIN);
            utilisateurRepository.save(admin);
            log.info("Compte administrateur créé : {}", adminEmail);
        }
    }
}
