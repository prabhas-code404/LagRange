package com.lagrange.services;

import org.springframework.stereotype.Service;

import com.google.protobuf.InvalidProtocolBufferException;
import com.lagrange.models.NetworkStatEntity;
import com.lagrange.models.SecurityEventEntity;
import com.lagrange.models.SystemMetricEntity;
import com.lagrange.repositories.NetworkStatRepository;
import com.lagrange.repositories.SecurityEventRepository;
import com.lagrange.repositories.SystemMetricRepository;
import com.lagrange.telemetry.grpc.AgentMessage;

@Service
public class TelemetryService {

    private final SystemMetricRepository systemMetricRepository;
    private final NetworkStatRepository networkStatRepository;
    private final SecurityEventRepository securityEventRepository; // 1. Added Security Repo

    // 2. Updated Constructor
    public TelemetryService(SystemMetricRepository systemMetricRepository, 
                            NetworkStatRepository networkStatRepository,
                            SecurityEventRepository securityEventRepository) {
        this.systemMetricRepository = systemMetricRepository;
        this.networkStatRepository = networkStatRepository;
        this.securityEventRepository = securityEventRepository;
    }

    public void processTelemetry(byte[] payload) {
        try {
            AgentMessage message = AgentMessage.parseFrom(payload);
            StringBuilder log = new StringBuilder(); 

            log.append("\n=== NEW TELEMETRY RECEIVED ===\n");
            log.append("Agent ID : ").append(message.getAgentId()).append("\n");
            
            switch (message.getPayloadCase()) {
                case SYSTEM_METRICS:
                    log.append("Data Type: SYSTEM METRICS (Saving to Database...)\n");
                    
                    SystemMetricEntity sysEntity = new SystemMetricEntity();
                    sysEntity.setAgentId(message.getAgentId());
                    sysEntity.setTimestampMs(message.getTimestampMs());
                    sysEntity.setCpuUsagePercent(message.getSystemMetrics().getCpuUsagePercent());
                    sysEntity.setRamUsedMb(message.getSystemMetrics().getRamUsedMb());
                    sysEntity.setRamTotalMb(message.getSystemMetrics().getRamTotalMb());
                    sysEntity.setDiskReadKbps(message.getSystemMetrics().getDiskReadKbps());
                    sysEntity.setDiskWriteKbps(message.getSystemMetrics().getDiskWriteKbps());
                    sysEntity.setActiveProcesses(message.getSystemMetrics().getActiveProcesses());
                    
                    systemMetricRepository.save(sysEntity);
                    
                    log.append("Status   : SUCCESSFULLY SAVED!\n");
                    break;
                    
                case NETWORK_STATS:
                    log.append("Data Type: NETWORK STATS (Saving to Database...)\n");
                    
                    NetworkStatEntity netEntity = new NetworkStatEntity();
                    netEntity.setAgentId(message.getAgentId());
                    netEntity.setTimestampMs(message.getTimestampMs());
                    netEntity.setActiveTcpConnections(message.getNetworkStats().getActiveTcpConnections());
                    netEntity.setActiveUdpConnections(message.getNetworkStats().getActiveUdpConnections());
                    netEntity.setNetworkTxKbps(message.getNetworkStats().getNetworkTxKbps());
                    netEntity.setNetworkRxKbps(message.getNetworkStats().getNetworkRxKbps());
                    
                    networkStatRepository.save(netEntity);
                    
                    log.append("Status   : SUCCESSFULLY SAVED!\n");
                    break;
                    
                case SECURITY_EVENT:
                    // 3. Save Security Events!
                    log.append("Data Type: SECURITY EVENT (Saving to Database...)\n");
                    
                    SecurityEventEntity secEntity = new SecurityEventEntity();
                    secEntity.setAgentId(message.getAgentId());
                    secEntity.setTimestampMs(message.getTimestampMs());
                    secEntity.setDescription(message.getSecurityEvent().getDescription());
                    
                    securityEventRepository.save(secEntity);
                    
                    log.append("Status   : SUCCESSFULLY SAVED!\n");
                    break;
                    
                case PAYLOAD_NOT_SET:
                    log.append("Warning   : Received empty payload block.\n");
                    break;
            }
            log.append("==============================\n");

            System.out.print(log.toString()); 

        } catch (InvalidProtocolBufferException e) {
            System.err.println(">>> ERROR: Failed to parse telemetry data! " + e.getMessage());
        }
    }
}
