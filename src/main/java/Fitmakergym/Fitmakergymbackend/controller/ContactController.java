package Fitmakergym.Fitmakergymbackend.controller;

import Fitmakergym.Fitmakergymbackend.entity.ContactUs;
import Fitmakergym.Fitmakergymbackend.service.ContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:8083")
public class ContactController {

    private final ContactService contactService;

    @PostMapping
    public String sendMessage(@RequestBody ContactUs message) {
        contactService.saveMessage(message);
        return "Message sent successfully!";
    }
}