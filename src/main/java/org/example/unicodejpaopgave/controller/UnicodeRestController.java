package org.example.unicodejpaopgave.controller;

import lombok.RequiredArgsConstructor;
import org.example.unicodejpaopgave.Repository.UnicodeRepository;
import org.example.unicodejpaopgave.model.Unicode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLOutput;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class UnicodeRestController {
    private final UnicodeRepository repo;


    @GetMapping("/unicode/{i}")
    public String unicodeToChar(@PathVariable int i) {
        char c = (char) i;

        return "unicode=" + i + " char=" + c;
    }


    @GetMapping("/char/{u}")
    public String charToUnicode(@PathVariable char u) {
        int unicode = u;
        return "passed char: " + u + " equals: " + unicode;

    }


    @PutMapping("/unicode/{id}")
    public ResponseEntity<Unicode> putUnicode(@PathVariable int id, @RequestBody Unicode unicode) {

        Optional<Unicode> optionalUnicode = repo.findById(id);


        if (optionalUnicode.isPresent()) {
            unicode.setId(id);
            Unicode savedUnicode = repo.save(unicode);
            System.out.print("succesfully updated unicode with ID: " + id + " new info: " + savedUnicode);


            return ResponseEntity.ok(optionalUnicode.get());
        } else {
            System.out.println("failed to find unicode with ID: " + id);
            return ResponseEntity.notFound().build();
        }

    }

    @DeleteMapping("/unicode/{id}")
    public ResponseEntity<String> deleteUnicode(@PathVariable int id) {

        Unicode unicode = repo.findById(id)
                .orElseThrow(() -> {
                    System.out.println("Failed to find unicode with ID: " + id);
                    return new RuntimeException("Failed to find unicode with ID: " + id);
                });

        repo.delete(unicode);
        System.out.println("Succesfully deleted unicode with ID: " + id);
        return ResponseEntity.ok("Succesfully deleted student with ID: " + id);
    }

}