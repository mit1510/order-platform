package com.freelance.order_platform.repository;

import com.freelance.order_platform.mongo.AuditLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditLogRepository
        extends MongoRepository<AuditLog, String> {
}
