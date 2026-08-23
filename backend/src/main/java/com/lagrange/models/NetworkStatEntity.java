package com.lagrange.models;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "network_stats")
public class NetworkStatEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "agent_id", nullable = false)
    private String agentId;

    @Column(name = "timestamp_ms", nullable = false)
    private Long timestampMs;

    @Column(name = "active_tcp_connections")
    private Integer activeTcpConnections;

    @Column(name = "active_udp_connections")
    private Integer activeUdpConnections;

    @Column(name = "network_tx_kbps")
    private Double networkTxKbps;

    @Column(name = "network_rx_kbps")
    private Double networkRxKbps;

    @Column(name = "created_at")
    private Instant createdAt = Instant.now();

    // --- GETTERS AND SETTERS ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAgentId() { return agentId; }
    public void setAgentId(String agentId) { this.agentId = agentId; }

    public Long getTimestampMs() { return timestampMs; }
    public void setTimestampMs(Long timestampMs) { this.timestampMs = timestampMs; }

    public Integer getActiveTcpConnections() { return activeTcpConnections; }
    public void setActiveTcpConnections(Integer activeTcpConnections) { this.activeTcpConnections = activeTcpConnections; }

    public Integer getActiveUdpConnections() { return activeUdpConnections; }
    public void setActiveUdpConnections(Integer activeUdpConnections) { this.activeUdpConnections = activeUdpConnections; }

    public Double getNetworkTxKbps() { return networkTxKbps; }
    public void setNetworkTxKbps(Double networkTxKbps) { this.networkTxKbps = networkTxKbps; }

    public Double getNetworkRxKbps() { return networkRxKbps; }
    public void setNetworkRxKbps(Double networkRxKbps) { this.networkRxKbps = networkRxKbps; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}