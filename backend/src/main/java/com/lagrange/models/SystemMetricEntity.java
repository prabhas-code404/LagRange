package com.lagrange.models;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // This tells Spring Boot: "Make a SQL table out of this class!"
@Table(name = "system_metrics") // The name of the table in PostgreSQL
public class SystemMetricEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // The primary key 

    @Column(name = "agent_id", nullable = false)
    private String agentId;

    @Column(name = "timestamp_ms", nullable = false)
    private Long timestampMs;

    @Column(name = "cpu_usage_percent")
    private Double cpuUsagePercent;

    @Column(name = "ram_used_mb")
    private Double ramUsedMb;

    @Column(name = "ram_total_mb")
    private Double ramTotalMb;

    @Column(name = "disk_read_kbps")
    private Double diskReadKbps;

    @Column(name = "disk_write_kbps")
    private Double diskWriteKbps;

    @Column(name = "active_processes")
    private Integer activeProcesses;

    @Column(name = "created_at")
    private Instant createdAt = Instant.now(); // Records exactly when the database saved it

    // --- GETTERS AND SETTERS ---
    // (Java needs these to read and write to the variables)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAgentId() { return agentId; }
    public void setAgentId(String agentId) { this.agentId = agentId; }

    public Long getTimestampMs() { return timestampMs; }
    public void setTimestampMs(Long timestampMs) { this.timestampMs = timestampMs; }

    public Double getCpuUsagePercent() { return cpuUsagePercent; }
    public void setCpuUsagePercent(Double cpuUsagePercent) { this.cpuUsagePercent = cpuUsagePercent; }

    public Double getRamUsedMb() { return ramUsedMb; }
    public void setRamUsedMb(Double ramUsedMb) { this.ramUsedMb = ramUsedMb; }

    public Double getRamTotalMb() { return ramTotalMb; }
    public void setRamTotalMb(Double ramTotalMb) { this.ramTotalMb = ramTotalMb; }

    public Double getDiskReadKbps() { return diskReadKbps; }
    public void setDiskReadKbps(Double diskReadKbps) { this.diskReadKbps = diskReadKbps; }

    public Double getDiskWriteKbps() { return diskWriteKbps; }
    public void setDiskWriteKbps(Double diskWriteKbps) { this.diskWriteKbps = diskWriteKbps; }

    public Integer getActiveProcesses() { return activeProcesses; }
    public void setActiveProcesses(Integer activeProcesses) { this.activeProcesses = activeProcesses; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}