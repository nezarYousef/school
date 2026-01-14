package com.example.projectfx.models;

public class Manager {
    private String name; // Private variable to store the name of the manager
    private String password; // Private variable to store the password of the manager

    public Manager() {
    }

    public Manager(String name, String password) {
        this.name = name; // Sets the name of the manager
        this.password = password; // Sets the password of the manager
    }

    public String getName() {
        return name; // Returns the name of the manager
    }

    public void setName(String name) {
        this.name = name; // Sets the name of the manager
    }

    public String getPassword() {
        return password; // Returns the password of the manager
    }

    public void setPassword(String password) {
        this.password = password; // Sets the password of the manager
    }

    @Override
    public String toString() {
        return name + ", " + password; // Returns a string representation of the manager
    }
}
