package com.smartcity.mobility.service;

import com.smartcity.mobility.model.Schedule;
import com.smartcity.mobility.model.TransportLine;
import com.smartcity.mobility.repository.ScheduleRepository;
import com.smartcity.mobility.repository.TransportLineRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class MobilityService {

    @Autowired
    private TransportLineRepository transportLineRepository;

    @Autowired
    private ScheduleRepository scheduleRepository;

    @PostConstruct
    public void initData() {
        if (transportLineRepository.count() == 0) {
            transportLineRepository.saveAll(Arrays.asList(
                    new TransportLine("L1", "BUS", "Centre Ville - Université", "ACTIVE"),
                    new TransportLine("L2", "METRO", "Nord - Sud", "ACTIVE"),
                    new TransportLine("L3", "TRAIN", "Gare Centrale - Aéroport", "DELAYED")));
        }

        if (scheduleRepository.count() == 0) {
            scheduleRepository.saveAll(Arrays.asList(
                    new Schedule("L1", "Centre Ville", "Université", "8:00", "08:30", "ON_TIME"),
                    new Schedule("L1", "Université", "Centre Ville", "09:00", "09:30", "DELAYED"),
                    new Schedule("L2", "Station Nord", "Station Sud", "10:00", "10:20", "ON_TIME")));
        }
    }

    public TransportLine saveLine(TransportLine line) {
        return transportLineRepository.save(line);
    }

    public Schedule saveSchedule(Schedule schedule) {
        return scheduleRepository.save(schedule);
    }

    public List<TransportLine> getAllLines() {
        return transportLineRepository.findAll();
    }

    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }
}
