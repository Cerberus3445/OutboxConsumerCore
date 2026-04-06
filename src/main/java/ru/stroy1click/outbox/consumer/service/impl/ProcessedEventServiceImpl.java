package ru.stroy1click.outbox.consumer.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.stroy1click.outbox.consumer.entity.ProcessedEvent;
import ru.stroy1click.outbox.consumer.repository.ProcessedEventRepository;
import ru.stroy1click.outbox.consumer.service.ProcessedEventService;

import java.util.Optional;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class ProcessedEventServiceImpl implements ProcessedEventService {

    private final ProcessedEventRepository processedEventRepository;

    @Override
    public Optional<ProcessedEvent> findByMessageId(Long messageId) {
        log.debug("findByMessageId {}", messageId);

        return this.processedEventRepository.findByMessageId(messageId);
    }

    @Override
    public void save(ProcessedEvent event) {
        log.debug("save {}", event);

        this.processedEventRepository.save(event);
    }
}
