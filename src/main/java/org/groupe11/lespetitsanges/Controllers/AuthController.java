package org.groupe11.lespetitsanges.Controllers;

import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.DTO.UtilisateursDTO;
import org.groupe11.lespetitsanges.Services.AuthService;
import org.groupe11.lespetitsanges.Services.LienInscriptionParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    @Autowired
    private AuthService authService;
    @Autowired
    private LienInscriptionParentService lienInscriptionParentService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody UtilisateursDTO utilisateursDto) {
        Map<String, String> tokens = authService.register(utilisateursDto);
        return ResponseEntity.ok(tokens);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String motDePasse = credentials.get("motDePasse");

        Map<String, String> tokens = authService.login(email, motDePasse);
        return ResponseEntity.ok(tokens);
    }

    @PostMapping("/refresh")
    public ResponseEntity<Map<String, String>> refreshToken(@RequestBody Map<String, String> request) {
        String refreshToken = request.get("refreshToken");

        Map<String, String> tokens = authService.refreshToken(refreshToken);
        if (tokens == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        return ResponseEntity.ok(tokens);
    }

    @GetMapping("/inscription-parent")
    public ResponseEntity<?> redirectionLienParent(@RequestParam String token) {
        String redirectUrl = lienInscriptionParentService.traiterLienEtRediriger(token);
        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(redirectUrl)).build();
    }
}
