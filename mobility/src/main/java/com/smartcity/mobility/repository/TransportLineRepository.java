package com.smartcity.mobility.repository;

import com.smartcity.mobility.model.TransportLine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransportLineRepository extends JpaRepository<TransportLine, Long> {
}
