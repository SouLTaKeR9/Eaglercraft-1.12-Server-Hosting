package com.example.homes.model;

public class Home {
    private String name;
    private String location;

    public Home(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }
}