package SpringBoot.Task_17.controller;

import SpringBoot.Task_17.service.MessageProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmailController {

    @Autowired
    private MessageProducer messageProducer;

    @PostMapping("/send-email")
    public ResponseEntity<String> sendEmail(@RequestParam String email) {
        messageProducer.sendMessage(email);
        return ResponseEntity.ok("Email request queued successfully");
    }
}

