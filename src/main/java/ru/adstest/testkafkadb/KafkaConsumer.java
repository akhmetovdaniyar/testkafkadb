package ru.adstest.testkafkadb;

import tools.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class KafkaConsumer {
    private final MessageRepository repository;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void listen(String message) {
        try {
            log.info("Received message: {}", message);

            MessageDto dto = objectMapper.readValue(message, MessageDto.class);

            MessageEntity entity = new MessageEntity();
            entity.setMsgId(dto.getMsg_id());
            entity.setFullName(dto.getFull_name());
            entity.setInn(dto.getInn());

            repository.save(entity);
            log.info("Message saved to DB with msgId: {}", dto.getMsg_id());

        } catch (Exception e) {
            log.error("Error processing kafka message", e);
        }
    }
}
