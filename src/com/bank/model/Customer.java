package com.bank.model;

/**
 * Represents a bank customer.
 * Demonstrates ENCAPSULATION: all fields are private with controlled
 * access through getters and validated setters.
 */
public class Customer {

    // ── Encapsulated fields ──────────────────────────────────────────
    private String customerId;
    private String name;
    private String email;
    private String phone;
    private String address;

    // ── Constructor ──────────────────────────────────────────────────
    public Customer(String customerId, String name, String email,
                    String phone, String address) {
        setCustomerId(customerId);
        setName(name);
        setEmail(email);
        setPhone(phone);
        setAddress(address);
    }

    // ── Getters ──────────────────────────────────────────────────────
    public String getCustomerId() { return customerId; }
    public String getName()       { return name; }
    public String getEmail()      { return email; }
    public String getPhone()      { return phone; }
    public String getAddress()    { return address; }

    // ── Validated setters (Encapsulation) ─────────────────────────────
    public void setCustomerId(String customerId) {
        if (customerId == null || customerId.isBlank())
            throw new IllegalArgumentException("Customer ID cannot be empty.");
        this.customerId = customerId.trim();
    }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Customer name cannot be empty.");
        this.name = name.trim();
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("Invalid email address.");
        this.email = email.trim().toLowerCase();
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}"))
            throw new IllegalArgumentException("Phone must be exactly 10 digits.");
        this.phone = phone.trim();
    }

    public void setAddress(String address) {
        if (address == null || address.isBlank())
            throw new IllegalArgumentException("Address cannot be empty.");
        this.address = address.trim();
    }

    // ── Polymorphism: toString() override ────────────────────────────
    @Override
    public String toString() {
        return String.format(
            "Customer [ID=%s, Name=%s, Email=%s, Phone=%s]",
            customerId, name, email, phone);
    }
}
