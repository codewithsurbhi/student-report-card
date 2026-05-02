package com.example.apiexample.service;
import java.util.List;

// ================= JAVA IMPORTS =================
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

// ================= SPRING =================
import org.springframework.stereotype.Service;

// ================= ENTITY =================
import com.example.apiexample.entity.StudentEntity;


// ================= ITEXT =================
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.PdfPTable;

@Service
public class PdfService {

    // ================= SINGLE STUDENT PDF =================
    public ByteArrayInputStream generatePdf(StudentEntity student) {

        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Paragraph title = new Paragraph("REPORT CARD", font);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph(" "));

            document.add(new Paragraph("Name: " + student.getStudentName()));
            document.add(new Paragraph("Class: " + student.getClassName()));
            document.add(new Paragraph("Section: " + student.getSection()));

            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);

            table.addCell("Subject");
            table.addCell("Marks");

            table.addCell("English");
            table.addCell(String.valueOf(student.getEnglish()));

            table.addCell("Hindi");
            table.addCell(String.valueOf(student.getHindi()));

            table.addCell("Maths");
            table.addCell(String.valueOf(student.getMaths()));

            table.addCell("Science");
            table.addCell(String.valueOf(student.getScience()));

            table.addCell("Social Science");
            table.addCell(String.valueOf(student.getSocialScience()));

            document.add(table);

            document.add(new Paragraph(" "));

            document.add(new Paragraph("Total: " + student.getTotalMarks()));
            document.add(new Paragraph("Percentage: " + student.getPercentage()));
            document.add(new Paragraph("Grade: " + student.getGrade()));

            document.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ByteArrayInputStream(out.toByteArray());
    }

    // ================= MULTIPLE STUDENTS PDF 🔥 =================
    public ByteArrayInputStream generateMultipleStudentsPdf(List<StudentEntity> students) {

        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);

            for (int i = 0; i < students.size(); i++) {

                StudentEntity student = students.get(i);

                Paragraph title = new Paragraph("REPORT CARD", font);
                title.setAlignment(Element.ALIGN_CENTER);
                document.add(title);

                document.add(new Paragraph(" "));

                document.add(new Paragraph("Name: " + student.getStudentName()));
                document.add(new Paragraph("Class: " + student.getClassName()));
                document.add(new Paragraph("Section: " + student.getSection()));

                document.add(new Paragraph(" "));

                PdfPTable table = new PdfPTable(2);
                table.setWidthPercentage(100);

                table.addCell("Subject");
                table.addCell("Marks");

                table.addCell("English");
                table.addCell(String.valueOf(student.getEnglish()));

                table.addCell("Hindi");
                table.addCell(String.valueOf(student.getHindi()));

                table.addCell("Maths");
                table.addCell(String.valueOf(student.getMaths()));

                table.addCell("Science");
                table.addCell(String.valueOf(student.getScience()));

                table.addCell("Social Science");
                table.addCell(String.valueOf(student.getSocialScience()));

                document.add(table);

                document.add(new Paragraph(" "));

                document.add(new Paragraph("Total: " + student.getTotalMarks()));
                document.add(new Paragraph("Percentage: " + student.getPercentage()));
                document.add(new Paragraph("Grade: " + student.getGrade()));

                // 👉 next page
                if (i < students.size() - 1) {
                    document.newPage();
                }
            }

            document.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}