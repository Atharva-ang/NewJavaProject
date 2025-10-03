package main.model;

import java.time.Instant;

public abstract class BaseEntity {
    private Long id;
    private Instant createdAt;
    private Instant updatedAt;

    public BaseEntity() {
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    // Call this whenever an entity is modified
    protected void touch() {
        this.updatedAt = Instant.now();
    }
}