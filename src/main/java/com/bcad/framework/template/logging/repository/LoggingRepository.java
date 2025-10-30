package com.bcad.framework.template.logging.repository;

import com.bcad.framework.template.logging.model.LoggingActivity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import java.util.UUID;

public interface LoggingRepository extends ReactiveCrudRepository<LoggingActivity, UUID> {
}
