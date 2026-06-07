package br.com.fiap.defenseshield.domain.model;

import br.com.fiap.defenseshield.domain.enums.AlertStatus;
import br.com.fiap.defenseshield.domain.enums.RiskType;
import br.com.fiap.defenseshield.domain.enums.Severity;

import java.time.LocalDateTime;
import java.util.Objects;

public class RiskAlert extends BaseAlert {

    private String title;
    private String description;
    private RiskType riskType;
    private Severity severity;
    private Double latitude;
    private Double longitude;
    private String source;
    private AlertStatus status;
    private LocalDateTime detectedAt;

    public RiskAlert(
            Long id,
            String title,
            String description,
            RiskType riskType,
            Severity severity,
            Double latitude,
            Double longitude,
            String source,
            AlertStatus status,
            LocalDateTime detectedAt,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        super(id, createdAt, updatedAt);
        this.title = Objects.requireNonNull(title, "title is required");
        this.description = Objects.requireNonNull(description, "description is required");
        this.riskType = Objects.requireNonNull(riskType, "riskType is required");
        this.severity = Objects.requireNonNull(severity, "severity is required");
        this.latitude = Objects.requireNonNull(latitude, "latitude is required");
        this.longitude = Objects.requireNonNull(longitude, "longitude is required");
        this.source = Objects.requireNonNull(source, "source is required");
        this.status = Objects.requireNonNull(status, "status is required");
        this.detectedAt = Objects.requireNonNull(detectedAt, "detectedAt is required");
    }

    public static RiskAlert create(
            String title,
            String description,
            RiskType riskType,
            Severity severity,
            Double latitude,
            Double longitude,
            String source,
            LocalDateTime detectedAt
    ) {
        LocalDateTime now = LocalDateTime.now();
        return new RiskAlert(
                null,
                title,
                description,
                riskType,
                severity,
                latitude,
                longitude,
                source,
                AlertStatus.OPEN,
                detectedAt,
                now,
                now
        );
    }

    public void updateDetails(
            String title,
            String description,
            RiskType riskType,
            Severity severity,
            Double latitude,
            Double longitude,
            String source,
            LocalDateTime detectedAt
    ) {
        this.title = Objects.requireNonNull(title, "title is required");
        this.description = Objects.requireNonNull(description, "description is required");
        this.riskType = Objects.requireNonNull(riskType, "riskType is required");
        this.severity = Objects.requireNonNull(severity, "severity is required");
        this.latitude = Objects.requireNonNull(latitude, "latitude is required");
        this.longitude = Objects.requireNonNull(longitude, "longitude is required");
        this.source = Objects.requireNonNull(source, "source is required");
        this.detectedAt = Objects.requireNonNull(detectedAt, "detectedAt is required");
        touch(LocalDateTime.now());
    }

    public void resolve() {
        this.status = AlertStatus.RESOLVED;
        touch(LocalDateTime.now());
    }

    public void startAnalysis() {
        this.status = AlertStatus.IN_ANALYSIS;
        touch(LocalDateTime.now());
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public RiskType getRiskType() {
        return riskType;
    }

    public Severity getSeverity() {
        return severity;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public String getSource() {
        return source;
    }

    public AlertStatus getStatus() {
        return status;
    }

    public LocalDateTime getDetectedAt() {
        return detectedAt;
    }
}
