package org.groupe11.lespetitsanges.Repository;

import org.groupe11.lespetitsanges.Entites.Admin;
import org.groupe11.lespetitsanges.Entites.Utilisateur;
import org.groupe11.lespetitsanges.Enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
    List<Utilisateur> findByRole(Role role);
    List<Utilisateur> findByActifTrue();
    List<Utilisateur> findByActifFalse();
}
