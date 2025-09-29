package org.groupe11.lespetitsanges.Services;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import org.groupe11.lespetitsanges.Entites.RapportScolaire;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class PdfService {

    public byte[] generateRapportScolairePdf(RapportScolaire rapport) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

            // Création du PDF
            PdfWriter writer = new PdfWriter(baos);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc);

            // Police
            PdfFont font = PdfFontFactory.createFont(StandardFonts.HELVETICA);

            // Contenu du PDF
            document.add(new Paragraph("Rapport Scolaire").setFont(font).setBold());
            document.add(new Paragraph("ID: " + rapport.getId()));
            document.add(new Paragraph("Nom de l'enfant: " + rapport.getEnfant()));
            document.add(new Paragraph("Classe: " + rapport.getNiveauAnnee()));
            document.add(new Paragraph("Notes: " + rapport.getMoyenneGeneral()));
            document.add(new Paragraph("Trimestre: " + rapport.getTrimestre()));
            document.add(new Paragraph("Absence: " + rapport.getAbsence()));
            document.add(new Paragraph("Photo :" + rapport.getPhotoEnfant()));
            document.add(new Paragraph("Remarques: " + rapport.getRemarque()));

            document.close();
            return baos.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la génération du PDF", e);
        }
    }
}
