package org.example.service;

import org.apache.kafka.clients.producer.Producer;
import org.example.domain.Resource;

import java.util.List;

public interface KafkaService {
    void send(Resource resource);
    void send(Producer producer, List<Resource> resources);
    void sendDelete(Resource resource);
    Producer getKafkaProducer();
}
