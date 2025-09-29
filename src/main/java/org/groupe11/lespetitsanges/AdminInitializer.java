package org.groupe11.lespetitsanges;

import io.github.cdimascio.dotenv.Dotenv;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.Entites.Admin;
import org.groupe11.lespetitsanges.Enums.Role;
import org.groupe11.lespetitsanges.Repository.AdminRepository;
import org.groupe11.lespetitsanges.Repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminInitializer {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AdminRepository adminRepository;

    private final Dotenv dotenv;

    // Constructeur
    public AdminInitializer() {
        // Charger le .env
        dotenv = Dotenv.configure()
                .directory(System.getProperty("user.dir"))
                .ignoreIfMissing()
                .load();
    }

    @PostConstruct
    public void init() {
        String email = dotenv.get("APP_ADMIN_EMAIL");
        String password = dotenv.get("APP_ADMIN_PASSWORD");

        if (email == null || password == null) {
            System.err.println("Variables APP_ADMIN_EMAIL ou APP_ADMIN_PASSWORD manquantes ");
            return;
        }

        boolean exists = utilisateurRepository.findByEmail(email).isPresent();
        if (!exists) {
            Admin admin = new Admin();
            admin.setEmail(email);
            admin.setMotDePasse(passwordEncoder.encode(password));
            admin.setRole(Role.ROLE_ADMIN);
            admin.setNom("Admin");
            admin.setActif(true);
            utilisateurRepository.save(admin);
            System.out.println("L'Admin créé avec succès.");
        } else {
            System.out.println("Un admin existe déjà.");
        }
    }
}
