package com.example.apiexample.controller;

// ================= JAVA IMPORTS =================
import java.io.ByteArrayInputStream;
import java.util.List;

// ================= SPRING IMPORTS =================
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// ================= ENTITY & SERVICE =================
import com.example.apiexample.entity.StudentEntity;
import com.example.apiexample.service.StudentService;
import com.example.apiexample.service.PdfService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @Autowired
    private PdfService pdfService;

    // ================= SAVE =================
    @PostMapping("/save")
    public ResponseEntity<String> saveStudent(@RequestBody StudentEntity student) {
        service.saveStudent(student);
        return ResponseEntity.ok("Student Saved Successfully");
    }

    // ================= SHOW ALL =================
    @GetMapping("/show")
    public ResponseEntity<List<StudentEntity>> getAllStudents() {
        return ResponseEntity.ok(service.getAllStudents());
    }

    // ================= SHOW BY ID =================
    @GetMapping("/{id}")
    public ResponseEntity<StudentEntity> getStudentById(@PathVariable Long id) {
        StudentEntity student = service.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    // ================= UPDATE MARKS =================
    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentEntity student) {

        StudentEntity existing = service.getStudentById(id);

        if (existing == null) {
            return ResponseEntity.notFound().build();
        }

        // 👉 Sirf marks update
        existing.setEnglish(student.getEnglish());
        existing.setHindi(student.getHindi());
        existing.setMaths(student.getMaths());
        existing.setScience(student.getScience());
        existing.setSocialScience(student.getSocialScience());

        service.saveStudent(existing);
        return ResponseEntity.ok("Marks Updated Successfully");
    }

    // ================= SINGLE PDF =================
    @GetMapping("/pdf/{id}")
    public ResponseEntity<InputStreamResource> downloadPdf(@PathVariable Long id) {

        StudentEntity student = service.getStudentById(id);
        ByteArrayInputStream pdf = pdfService.generatePdf(student);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=reportcard_" + id + ".pdf");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(pdf));
    }

    // ================= MULTIPLE PDF (NEW) =================
    @GetMapping("/pdf/multiple")
    public ResponseEntity<byte[]> downloadMultiplePdf(@RequestParam List<Long> ids) {

        // 👉 multiple students fetch
        List<StudentEntity> students = service.getStudentsByIds(ids);

        // 👉 generate combined PDF
        ByteArrayInputStream pdf = pdfService.generateMultipleStudentsPdf(students);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=students_report.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf.readAllBytes());
    }
}