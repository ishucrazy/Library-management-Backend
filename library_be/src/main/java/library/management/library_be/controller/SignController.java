package library.management.library_be.controller;

import library.management.library_be.model.Sign;
import library.management.library_be.service.SignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sign")
@CrossOrigin(origins = "http://localhost:5173")

public class SignController {

    @Autowired
    private SignService signService;

    @PostMapping("/register")
    public ResponseEntity<String> signUpUser(@RequestBody Sign sign)
     {
        try {
            String result = signService.signUpUser(sign);
            if (result.equals("Successfully signed up")) {
                return ResponseEntity.ok(result);
            }
            return ResponseEntity.badRequest().body(result);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }     

    @PostMapping("/login")
    public ResponseEntity<String> signInUser(@RequestBody Sign sign)
     {
        try {
            String result = signService.signInUser(sign);
            if (result.equals("Successfully Logged in")) {
                return ResponseEntity.ok(result);
            } else {
                return ResponseEntity.status(401).body(result);
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getMessage());
        }
    }
}
