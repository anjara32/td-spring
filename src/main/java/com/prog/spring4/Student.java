package com.prog.spring4;

public class Student {
    private String reference;
    private String firstName;
    private String lastName;

    // Constructeurs
    public Student() {}

    public Student(String reference, String firstName, String lastName) {
        this.reference = reference;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Getters et Setters
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
}
