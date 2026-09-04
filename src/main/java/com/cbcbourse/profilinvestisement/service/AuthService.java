package com.cbcbourse.profilinvestisement.service;

import com.cbcbourse.profilinvestisement.dto.AuthDto.AuthResponse;
import com.cbcbourse.profilinvestisement.dto.AuthDto.LoginRequest;
import com.cbcbourse.profilinvestisement.dto.AuthDto.RegisterRequest;
import com.cbcbourse.profilinvestisement.model.Utilisateur;
import com.cbcbourse.profilinvestisement.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        if (utilisateurRepository.existsByEmail(request.email()))
            throw new IllegalArgumentException("Email déjà utilisé : " + request.email());

        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(request.nom());
        utilisateur.setEmail(request.email());
        utilisateur.setMotDePasse(passwordEncoder.encode(request.motDePasse()));
        utilisateur.setRole(request.role());

        utilisateurRepository.save(utilisateur);
        return new AuthResponse(jwtService.generateToken(utilisateur), utilisateur.getEmail(), utilisateur.getNom(), utilisateur.getRole());
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.motDePasse())
        );
        Utilisateur utilisateur = utilisateurRepository.findByEmail(request.email())
                .orElseThrow();
        return new AuthResponse(jwtService.generateToken(utilisateur), utilisateur.getEmail(), utilisateur.getNom(), utilisateur.getRole());
    }
}
