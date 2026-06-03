package com.example.ss7b3.model;
import java.util.UUID;

public class Task {

    private UUID id;
    private String creator;
    private String owner;

    public Task(UUID id, String creator, String owner) {
        this.id = id;
        this.creator = creator;
        this.owner = owner;
    }

    public UUID getId() {
        return id;
    }

    public String getCreator() {
        return creator;
    }

    public String getOwner() {
        return owner;
    }
}