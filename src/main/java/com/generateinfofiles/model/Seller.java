package com.generateinfofiles.model;

public class Seller {
    private final String id;
    private final String firstName;
    private final String lastName;
    private final String branch;
    private final String email;
    private final String phone;

    public Seller(String id, String firstName, String lastName,
                  String branch, String email, String phone) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.branch = branch;
        this.email = email;
        this.phone = phone;
    }

    public String getId()        { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public String getBranch()    { return branch; }
    public String getEmail()     { return email; }
    public String getPhone()     { return phone; }

    @Override
    public String toString() {
        return String.format("Seller{id='%s', name='%s %s', branch='%s'}",
                id, firstName, lastName, branch);
    }
}