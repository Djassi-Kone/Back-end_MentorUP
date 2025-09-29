package org.groupe11.lespetitsanges.Services;

import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.Config.JwtService;
import org.groupe11.lespetitsanges.DTO.UtilisateursDTO;
import org.groupe11.lespetitsanges.Entites.Utilisateur;
import org.groupe11.lespetitsanges.Enums.Role;
import org.groupe11.lespetitsanges.Repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private AuthenticationManager authenticationManager;

    public Map<String, String> register(UtilisateursDTO dto) {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(dto.getNom());
        utilisateur.setPrenom(dto.getPrenom());
        utilisateur.setEmail(dto.getEmail());
        utilisateur.setMotDePasse(dto.getMotDePasse());
        utilisateur.setNumeroTel(dto.getNumeroTel());
        utilisateur.setAdresse(dto.getAdresse());
        utilisateur.setPhotoProfil(dto.getPhotoProfil());

        if (dto.getRole() != null) {
            utilisateur.setRole(Role.valueOf(String.valueOf(dto.getRole())));
        } else {
            utilisateur.setRole(Role.ROLE_ADMIN);
        }
        utilisateur.setActif(dto.getActive() != null ? dto.getActive() : true);

        // encoder le mot de passe
        if (utilisateur.getMotDePasse() == null || utilisateur.getMotDePasse().isBlank()) {
            throw new IllegalArgumentException("Le mot de passe ne peut pas être vide.");
        }

        utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));

        utilisateurRepository.save(utilisateur);

        // générer access + refresh token
        String accessToken = jwtService.generateToken(utilisateur);
        String refreshToken = jwtService.generateRefreshToken(utilisateur);

        return Map.of(
                "accessToken", accessToken,
                "refreshToken", refreshToken
        );
    }

    public Map<String, String> login(String email, String motDePasse) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, motDePasse)
        );

        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        String accessToken = jwtService.generateToken(utilisateur);
        String refreshToken = jwtService.generateRefreshToken(utilisateur);

        return Map.of(
                "accessToken", accessToken,
                "refreshToken", refreshToken
        );
    }

    public Map<String, String> refreshToken(String refreshToken) {
        String email = jwtService.extractUsername(refreshToken);

        UserDetails utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        if (jwtService.isTokenValid(refreshToken, utilisateur)) {
            String newAccessToken = jwtService.generateToken(utilisateur);

            return Map.of(
                    "accessToken", newAccessToken,
                    "refreshToken", refreshToken // on renvoie le même refresh token
            );
        }
        return null;
    }
}
