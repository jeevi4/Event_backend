package com.kce.Event.repository;

import com.kce.Event.entity.AdminEvents;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface EventRepository extends MongoRepository<AdminEvents, String> {
    List<AdminEvents> findByAdminId(String adminId);
}