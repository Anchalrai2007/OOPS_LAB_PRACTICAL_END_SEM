package com.example.contact.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import com.example.contact.model.Contact;

@Service
public class ContactService {

    private List<Contact> students = new ArrayList<>();

    public List<Contact> getAllStudents() {
        return students;
    }

    public String addStudent(Contact s) {
        for (Contact st : students) {
            if (st.getId() == s.getId()) {
                return "Duplicate Student ID not allowed";
            }
        }
        students.add(s);
        return "Student added successfully";
    }

    public String updateStudent(int id, Contact s) {
        for (Contact st : students) {
            if (st.getId() == id) {
                st.setName(s.getName());
                st.setPhone(s.getPhone());
                return "Student updated successfully";
            }
        }
        return "Student not found";
    }

    public String deleteStudent(int id) {
        boolean removed = students.removeIf(st -> st.getId() == id);
        return removed ? "Student deleted successfully" : "Student not found";
    }
}
