package model;

import java.time.Instant;
import java.util.UUID;

public abstract class BaseEntity {
    protected String id;
    protected Instant createdAt;
    protected Instant updatedAt;

    public Instant getCreatedAt() {
        return createdAt;
    }
    public Instant getUpdatedAt() {
        return updatedAt;
    }
    public String getId() {
        return id;
    }
    protected BaseEntity() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }
    public void touch(){
        this.updatedAt = Instant.now();
    }
}
