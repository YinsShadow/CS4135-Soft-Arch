package com.example.payment_service.controller;

import com.example.payment_service.model.Fine;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {

    private List<Fine> userFines = new ArrayList<>(List.of(
            new Fine("f1", 15.50, "UNPAID"),
            new Fine("f2", 5.00, "PAID")
    ));

    @GetMapping("/fines/me")
    public ResponseEntity<List<Fine>> getMyFines() {
        return ResponseEntity.ok(userFines);
    }

    @PostMapping("/fines/{fineId}/pay")
    public ResponseEntity<String> payFine(@PathVariable String fineId) {
        for (Fine f : userFines) {
            if (f.getFineId().equals(fineId) && "UNPAID".equals(f.getStatus())) {
                f.setStatus("PAID");
                return ResponseEntity.ok("Fine paid successfully");
            }
        }
        return ResponseEntity.badRequest().body("Fine not found or already paid");
    }

    // Admin/Test endpoint to easily generate a new fine
    @PostMapping("/fines/issue")
    public ResponseEntity<Fine> issueFine(@RequestParam double amount) {
        String newFineId = UUID.randomUUID().toString().substring(0, 8);
        Fine newFine = new Fine(newFineId, amount, "UNPAID");
        userFines.add(newFine);
        return ResponseEntity.ok(newFine);
    }
}