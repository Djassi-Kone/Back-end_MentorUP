package org.groupe11.lespetitsanges.Controllers;

import lombok.RequiredArgsConstructor;
import org.groupe11.lespetitsanges.Services.RapportFinancierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping("/api/rapports-financiers")
@RequiredArgsConstructor
public class RapportFinancierController {

        @Autowired
        RapportFinancierService rapportFinancierService;

        public void RapportFinacierController(RapportFinancierService rapportService) {
            this.rapportFinancierService = rapportService;
        }

        // Télécharger le rapport PDF
        @GetMapping("/{parrainId}/rapport")
        public ResponseEntity<InputStreamResource> downloadRapport(@PathVariable Long parrainId) {
            ByteArrayInputStream bis = rapportFinancierService.generateRapportPdf(parrainId);

            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Disposition", "attachment; filename=rapport_parrain_" + parrainId + ".pdf");

            return ResponseEntity.ok()
                    .headers(headers)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(new InputStreamResource(bis));
        }



}

