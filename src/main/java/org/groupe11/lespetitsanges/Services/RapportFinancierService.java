package org.groupe11.lespetitsanges.Services;

import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.*;
import org.groupe11.lespetitsanges.Entites.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class RapportFinancierService {

        @Autowired
        private ParrainService parrainService;

        public RapportFinancierService(ParrainService parrainService) {
            this.parrainService = parrainService;
        }

        // Générer un rapport PDF
        public ByteArrayInputStream generateRapportPdf(Long parrainId) {
            try {
                ByteArrayOutputStream out = new ByteArrayOutputStream();

                PdfWriter writer = new PdfWriter(out);
                PdfDocument pdfDoc = new PdfDocument(writer);
                Document document = new Document(pdfDoc);

                //Titre
                document.add(new Paragraph("Rapport du Parrain")
                        .setBold()
                        .setFontSize(18));

                document.add(new Paragraph("Parrain ID : " + parrainId));
                document.add(new Paragraph(" "));

                // Versements
                List<Paiement> paiements = parrainService.getVersementsByParrain(parrainId);
                document.add(new Paragraph("Historique des Versements").setBold());
                Table tableVersements = new Table(new float[]{100F, 100F, 100F});
                tableVersements.addCell("Date");
                tableVersements.addCell("Montant");
                tableVersements.addCell("Enfant ID");

                for (Paiement p : paiements) {
                    tableVersements.addCell(p.getDatePaiement().toString());
                    tableVersements.addCell(p.getMontant() + " FCFA");
                    tableVersements.addCell(p.getEnfant().getId().toString());
                }
                document.add(tableVersements);
                document.add(new Paragraph(" "));

                // Dépenses
                List<Depense> depenses = parrainService.getDepensesByParrain(parrainId);
                document.add(new Paragraph("Dépenses liées aux Versements").setBold());
                Table tableDepenses = new Table(new float[]{100F, 200F, 100F});
                tableDepenses.addCell("Date");
                tableDepenses.addCell("Description");
                tableDepenses.addCell("Montant");

                for (Depense d : depenses) {
                    tableDepenses.addCell(d.getDateDepense().toString());
                    tableDepenses.addCell(d.getDescription());
                    tableDepenses.addCell(d.getMontant() + " FCFA");
                }
                document.add(tableDepenses);
                document.add(new Paragraph(" "));

                // Enfants parrainés
                List<Enfant> enfants = parrainService.getEnfantsParraines(parrainId);
                document.add(new Paragraph("Enfants Parrainés").setBold());
                for (Enfant e : enfants) {
                    document.add(new Paragraph("- " + e.getNom() + " " + e.getPrenom() + " (ID: " + e.getId() + ")"));
                }

                document.close();
                return new ByteArrayInputStream(out.toByteArray());

            } catch (Exception e) {
                throw new RuntimeException("Erreur lors de la génération du PDF", e);
            }
        }


}
