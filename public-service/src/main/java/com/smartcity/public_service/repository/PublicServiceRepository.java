package com.smartcity.public_service.repository;

import com.smartcity.public_service.model.PublicService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PublicServiceRepository extends JpaRepository<PublicService, String> {
}
