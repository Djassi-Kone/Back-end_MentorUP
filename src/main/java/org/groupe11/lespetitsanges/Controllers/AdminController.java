package org.groupe11.lespetitsanges.Controllers;

import org.groupe11.lespetitsanges.Entites.Utilisateur;
import org.groupe11.lespetitsanges.Enums.Role;
import org.groupe11.lespetitsanges.Services.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // Lister tous les utilisateurs
    @GetMapping("/users")
    public ResponseEntity<List<Utilisateur>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }

    // Lister par rôle
    @GetMapping("/users/role/{role}")
    public ResponseEntity<List<Utilisateur>> getUsersByRole(@PathVariable Role role) {
        return ResponseEntity.ok(adminService.getUsersByRole(role));
    }

    // Lister actifs
    @GetMapping("/users/active")
    public ResponseEntity<List<Utilisateur>> getActiveUsers() {
        return ResponseEntity.ok(adminService.getActiveUsers());
    }

    // Lister inactifs
    @GetMapping("/users/inactive")
    public ResponseEntity<List<Utilisateur>> getInactiveUsers() {
        return ResponseEntity.ok(adminService.getInactiveUsers());
    }

    // Consulter un utilisateur
    @GetMapping("/users/{id}")
    public ResponseEntity<Utilisateur> getUserById(@PathVariable Long id) {
        return adminService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Activer un utilisateur
    @PutMapping("/users/{id}/activate")
    public ResponseEntity<Utilisateur> activateUser(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.activateUser(id));
    }

    // Désactiver un utilisateur
    @PutMapping("/users/{id}/deactivate")
    public ResponseEntity<Utilisateur> deactivateUser(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.deactivateUser(id));
    }

    // Supprimer un utilisateur (non recommandé)
    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        adminService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}

