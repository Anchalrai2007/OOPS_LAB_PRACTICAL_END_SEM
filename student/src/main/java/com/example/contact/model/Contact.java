package com.example.contact.model;

public class Contact {

    private int id;
    private String name;
    private String phone;

    public Contact() {}

    public Contact(int id, String name, String phone) { // ✅ constructor update
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {          // ✅ getter updated
        return phone;
    }
    public void setPhone(String phone) { // ✅ setter updated
        this.phone = phone;
    }
}
