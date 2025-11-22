package com.example.studentresult;

import com.opencsv.CSVWriter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    // Simple in-memory "database"
    private final List<Student> students = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@RequestBody Student s) {
        s.setId(idCounter.getAndIncrement());
        if (s.getMarksTotal() == null) s.setMarksTotal(100);
        students.add(s);
        return s;
    }

    // READ ALL
    @GetMapping
    public List<Student> getAll() {
        return students;
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable int id) {
        Optional<Student> result = students.stream()
                .filter(s -> s.getId() != null && s.getId() == id)
                .findFirst();
        return result.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        boolean removed = students.removeIf(s -> s.getId() != null && s.getId() == id);
        return removed ? ResponseEntity.noContent().build()
                       : ResponseEntity.notFound().build();
    }

    // EXPORT CSV
    @GetMapping("/export")
    public ResponseEntity<String> exportCsv() {
        StringWriter sw = new StringWriter();
        CSVWriter writer = new CSVWriter(sw);

        String[] header = {"id", "roll", "name", "class", "year", "marksTotal", "marksObtained"};
        writer.writeNext(header);

        for (Student s : students) {
            String[] row = {
                    s.getId() == null ? "" : s.getId().toString(),
                    s.getRoll(),
                    s.getName(),
                    s.getClazz(),
                    s.getYear() == null ? "" : s.getYear().toString(),
                    s.getMarksTotal() == null ? "" : s.getMarksTotal().toString(),
                    s.getMarksObtained() == null ? "" : s.getMarksObtained().toString()
            };
            writer.writeNext(row);
        }

        try { writer.close(); } catch (Exception ignored) {}

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=students.csv");
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.TEXT_PLAIN)
                .body(sw.toString());
    }
}
