package ru.stroy1click.outbox.consumer.service;

import ru.stroy1click.outbox.consumer.entity.ProcessedEvent;

import java.util.Optional;

public interface ProcessedEventService {

    Optional<ProcessedEvent> findByMessageId(Long messageId);

    void save(ProcessedEvent event);
}
