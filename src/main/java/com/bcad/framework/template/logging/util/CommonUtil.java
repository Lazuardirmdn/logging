package com.bcad.framework.template.logging.util;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
public class CommonUtil {

    public Mono<UUID> generateUniqueUUID(ReactiveCrudRepository<?, UUID> repository) {
        UUID uuid = UUID.randomUUID();
        return repository.existsById(uuid)
                .flatMap(exists -> Boolean.TRUE.equals(exists)
                        ? generateUniqueUUID(repository)
                        : Mono.just(uuid));
    }

}
