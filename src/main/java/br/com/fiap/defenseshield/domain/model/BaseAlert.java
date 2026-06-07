package br.com.fiap.defenseshield.domain.model;

import java.time.LocalDateTime;

public abstract class BaseAlert {

    private Long id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    protected BaseAlert(Long id, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    protected void assignId(Long id) {
        this.id = id;
    }

    protected void markCreated(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        this.updatedAt = createdAt;
    }

    protected void touch(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
