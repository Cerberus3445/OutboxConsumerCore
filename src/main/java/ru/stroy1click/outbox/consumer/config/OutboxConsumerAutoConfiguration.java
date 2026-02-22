package ru.stroy1click.outbox.consumer.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import ru.stroy1click.outbox.consumer.repository.ProcessedEventRepository;
import ru.stroy1click.outbox.consumer.service.ProcessedEventService;
import ru.stroy1click.outbox.consumer.service.impl.ProcessedEventServiceImpl;

@AutoConfiguration
public class OutboxConsumerAutoConfiguration {

    @Bean
    public ProcessedEventService processedEventService(ProcessedEventRepository processedEventRepository) {
        return new ProcessedEventServiceImpl(processedEventRepository);
    }
}
