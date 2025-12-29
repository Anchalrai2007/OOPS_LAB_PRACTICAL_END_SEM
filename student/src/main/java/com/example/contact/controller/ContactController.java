package com.example.contact.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.contact.model.Contact;
import com.example.contact.service.ContactService;

@RestController
@RequestMapping("/students")
@CrossOrigin("*")
public class ContactController {

    private final ContactService service;

    public ContactController(ContactService service) {
        this.service = service;
    }

    @GetMapping
    public List<Contact> getAllStudents() {
        return service.getAllStudents();
    }

    @PostMapping
    public String addStudent(@RequestBody Contact s) {
        return service.addStudent(s);
    }

    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Contact s) {
        return service.updateStudent(id, s);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        return service.deleteStudent(id);
    }
}
