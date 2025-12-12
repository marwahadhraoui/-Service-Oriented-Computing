package com.smartcity.emergency.service;

import com.smartcity.emergency.grpc.*;
import com.smartcity.emergency.grpc.ActiveAlertsRequest;
import com.smartcity.emergency.grpc.AlertList;
import com.smartcity.emergency.grpc.AlertPriority;
import com.smartcity.emergency.grpc.AlertResponse;
import com.smartcity.emergency.grpc.AlertStatus;
import com.smartcity.emergency.grpc.AlertStatusRequest;
import com.smartcity.emergency.grpc.AlertStatusType;
import com.smartcity.emergency.grpc.AlertStreamRequest;
import com.smartcity.emergency.grpc.AlertType;
import com.smartcity.emergency.grpc.EmergencyAlert;
import com.smartcity.emergency.grpc.EmergencyServiceGrpc;
import com.smartcity.emergency.grpc.UpdateAlertRequest;
import io.grpc.stub.StreamObserver;
//import org.springframework.grpc.server.service.GrpcService;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@GrpcService
@Service
public class EmergencyServiceImpl extends EmergencyServiceGrpc.EmergencyServiceImplBase {

    private final Map<String,EmergencyAlert> activeAlerts = new ConcurrentHashMap<>();
    private final List<StreamObserver<EmergencyAlert>> alertStreams = new CopyOnWriteArrayList<>();

    // Unités d'urgence disponibles
    private final List<String> emergencyUnits = Arrays.asList(
            "AMB-001", "AMB-002", "FIR-001", "FIR-002", "POL-001", "POL-002"
    );

    public EmergencyServiceImpl() {
        System.out.println(">>> EmergencyServiceImpl BEAN INITIALIZED <<<");
    }
    @Override
    public void sendAlert(EmergencyAlert request, StreamObserver<AlertResponse> responseObserver) {
        try {
            String alertId = request.getAlertId().isEmpty() ?
                    "ALERT-" + System.currentTimeMillis() : request.getAlertId();

            // Créer une copie de l'alerte avec ID
            EmergencyAlert alertWithId = request.toBuilder()
                    .setAlertId(alertId)
                    .setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                    .build();

            // Stocker l'alerte
            activeAlerts.put(alertId, alertWithId);

            // Assigner une unité automatiquement
            String assignedUnit = assignEmergencyUnit(request.getPriority());
            int estimatedTime = calculateEstimatedResponseTime(request.getLocation());

            // Notifier tous les streams
            notifyAlertStreams(alertWithId);

            // Construire la réponse
            AlertResponse response = AlertResponse.newBuilder()
                    .setAlertId(alertId)
                    .setMessage("Alerte reçue et en cours de traitement")
                    .setSuccess(true)
                    .setAssignedUnit(assignedUnit)
                    .setEstimatedResponseTime(estimatedTime)
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

            System.out.println("Alerte reçue: " + alertId + " - Type: " + request.getAlertType());

        } catch (Exception e) {
            AlertResponse errorResponse = AlertResponse.newBuilder()
                    .setSuccess(false)
                    .setMessage("Erreur lors du traitement de l'alerte: " + e.getMessage())
                    .build();
            responseObserver.onNext(errorResponse);
            responseObserver.onCompleted();
        }
    }

    @Override
    public void getAlertStatus(AlertStatusRequest request, StreamObserver<AlertStatus> responseObserver) {
        String alertId = request.getAlertId();
        EmergencyAlert alert = activeAlerts.get(alertId);

        if (alert != null) {
            AlertStatus status = AlertStatus.newBuilder()
                    .setAlertId(alertId)
                    .setStatus(AlertStatusType.ACKNOWLEDGED)
                    .setUpdateTime(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                    .setAssignedTeam("Équipe d'intervention")
                    .setNotes("Alerte en cours de traitement")
                    .build();

            responseObserver.onNext(status);
        } else {
            AlertStatus status = AlertStatus.newBuilder()
                    .setAlertId(alertId)
                    .setStatus(AlertStatusType.CANCELLED)
                    .setUpdateTime(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                    .setNotes("Alerte non trouvée")
                    .build();

            responseObserver.onNext(status);
        }

        responseObserver.onCompleted();
    }

    @Override
    public void listActiveAlerts(ActiveAlertsRequest request, StreamObserver<AlertList> responseObserver) {
        AlertList.Builder alertListBuilder = AlertList.newBuilder();

        activeAlerts.values().stream()
                .filter(alert ->
                        request.getTypeFilter() == AlertType.UNRECOGNIZED ||
                                alert.getAlertType() == request.getTypeFilter())
                .filter(alert ->
                        request.getPriorityFilter() == AlertPriority.UNRECOGNIZED ||
                                alert.getPriority() == request.getPriorityFilter())
                .forEach(alertListBuilder::addAlerts);

        alertListBuilder.setTotalCount(alertListBuilder.getAlertsCount());

        responseObserver.onNext(alertListBuilder.build());
        responseObserver.onCompleted();
    }

    @Override
    public void updateAlertStatus(UpdateAlertRequest request, StreamObserver<AlertStatus> responseObserver) {
        String alertId = request.getAlertId();
        EmergencyAlert alert = activeAlerts.get(alertId);

        if (alert != null) {
            AlertStatus status = AlertStatus.newBuilder()
                    .setAlertId(alertId)
                    .setStatus(request.getNewStatus())
                    .setUpdateTime(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                    .setAssignedTeam(request.getAssignedTeam())
                    .setNotes(request.getNotes())
                    .build();

            // Si résolu, retirer des alertes actives
            if (request.getNewStatus() == AlertStatusType.RESOLVED ||
                    request.getNewStatus() == AlertStatusType.CANCELLED) {
                activeAlerts.remove(alertId);
            }

            responseObserver.onNext(status);
        } else {
            AlertStatus status = AlertStatus.newBuilder()
                    .setAlertId(alertId)
                    .setStatus(AlertStatusType.CANCELLED)
                    .setUpdateTime(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                    .setNotes("Alerte non trouvée")
                    .build();

            responseObserver.onNext(status);
        }

        responseObserver.onCompleted();
    }

    @Override
    public void streamAlerts(AlertStreamRequest request, StreamObserver<EmergencyAlert> responseObserver) {
        alertStreams.add(responseObserver);

        // Envoyer les alertes actives existantes
        activeAlerts.values().stream()
                .filter(alert -> filterAlert(alert, request.getFilterType()))
                .forEach(responseObserver::onNext);
    }

    // Méthodes utilitaires
    private String assignEmergencyUnit(AlertPriority priority) {
        Random random = new Random();
        switch (priority) {
            case CRITICAL:
            case HIGH:
                return emergencyUnits.get(random.nextInt(2)); // Premières unités
            case MEDIUM:
                return emergencyUnits.get(2 + random.nextInt(2));
            case LOW:
            default:
                return emergencyUnits.get(4 + random.nextInt(2));
        }
    }

    private int calculateEstimatedResponseTime(String location) {
        // Simulation du temps de réponse basé sur la localisation
        Random random = new Random();
        return 5 + random.nextInt(20); // 5-25 minutes
    }

    private void notifyAlertStreams(EmergencyAlert alert) {
        Iterator<StreamObserver<EmergencyAlert>> iterator = alertStreams.iterator();
        while (iterator.hasNext()) {
            StreamObserver<EmergencyAlert> stream = iterator.next();
            try {
                stream.onNext(alert);
            } catch (Exception e) {
                iterator.remove();
            }
        }
    }

    private boolean filterAlert(EmergencyAlert alert, String filterType) {
        if (filterType.isEmpty() || "ALL".equals(filterType)) {
            return true;
        }

        switch (filterType) {
            case "HIGH_PRIORITY":
                return alert.getPriority() == AlertPriority.HIGH ||
                        alert.getPriority() == AlertPriority.CRITICAL;
            case "MEDICAL":
                return alert.getAlertType() == AlertType.MEDICAL;
            case "FIRE":
                return alert.getAlertType() == AlertType.FIRE;
            case "ACCIDENT":
                return alert.getAlertType() == AlertType.ACCIDENT;
            default:
                return true;
        }
    }
}