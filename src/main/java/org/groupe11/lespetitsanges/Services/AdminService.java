package org.groupe11.lespetitsanges.Services;

import org.groupe11.lespetitsanges.Entites.Utilisateur;
import org.groupe11.lespetitsanges.Enums.Role;
import org.groupe11.lespetitsanges.Repository.AdminRepository;
import org.groupe11.lespetitsanges.Repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;
    @Autowired
    private AdminRepository adminRepository;

    public AdminService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    // Lister tous les utilisateurs
    public List<Utilisateur> getAllUsers() {
        return utilisateurRepository.findAll();
    }

    // Lister les utilisateurs par rôle
    public List<Utilisateur> getUsersByRole(Role role) {
        return adminRepository.findByRole(role);
    }

    // Lister les utilisateurs actifs
    public List<Utilisateur> getActiveUsers() {
        return adminRepository.findByActifTrue();
    }

    // Lister les utilisateurs inactifs
    public List<Utilisateur> getInactiveUsers() {
        return adminRepository.findByActifFalse();
    }

    // Consulter un utilisateur
    public Optional<Utilisateur> getUserById(Long id) {
        return utilisateurRepository.findById(id);
    }

    // Activer un utilisateur
    public Utilisateur activateUser(Long id) {
        Utilisateur user = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        user.isActif(true);
        return utilisateurRepository.save(user);
    }

    // Désactiver un utilisateur
    public Utilisateur deactivateUser(Long id) {
        Utilisateur user = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        user.isActif(false);
        return utilisateurRepository.save(user);
    }

    // Supprimer un utilisateur
    public void deleteUser(Long id) {
        utilisateurRepository.deleteById(id);
    }
}

