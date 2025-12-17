package com.smartcity.event_orchestrator.client;

import com.smartcity.emergency.grpc.EmergencyServiceGrpc;
import com.smartcity.emergency.grpc.EmergencyAlert;
import com.smartcity.emergency.grpc.AlertResponse;
import com.smartcity.emergency.grpc.AlertStatus;
import com.smartcity.emergency.grpc.AlertStatusRequest;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;

@Component
public class EmergencyGrpcClient {

    @GrpcClient("emergency-service")
    private EmergencyServiceGrpc.EmergencyServiceBlockingStub emergencyStub;

    public AlertResponse sendAlert(EmergencyAlert alert) {
        return emergencyStub.sendAlert(alert);
    }

    public AlertStatus getAlertStatus(String alertId) {
        AlertStatusRequest request = AlertStatusRequest.newBuilder().setAlertId(alertId).build();
        return emergencyStub.getAlertStatus(request);
    }
}
