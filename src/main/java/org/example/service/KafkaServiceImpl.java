package org.example.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.example.domain.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Properties;

/**
 * Implements functionality to communicate with kafka
 */
@Service("kafkaService")
public class KafkaServiceImpl implements KafkaService {
    private static final Logger logger = LoggerFactory.getLogger(KafkaServiceImpl.class);
    @Value("${local.kafka.topic}")
    private String kafkaTopic;
    @Value("${local.kafka.delete.topic}")
    private String deleteTopic;
    @Value("${local.kafka.host}")
    private String kafkaHost;

    private ObjectMapper objectMapper;

    public KafkaServiceImpl() {
        objectMapper = new ObjectMapper();
    }

    @Override
    public void send(Resource resource) {
        Producer producer = getKafkaProducer();
        ProducerRecord<String, String> rec = getProducerRecord(resource);
        if (rec != null) {
            producer.send(rec);
        }
        producer.close();
    }

    @Override
    public void sendDelete(Resource resource) {
        Producer producer = getKafkaProducer();
        ProducerRecord<String, String> rec = new ProducerRecord<>(deleteTopic, "resourceId", resource.getId().toString());
        producer.send(rec);
        producer.close();
    }

    @Override
    public void send(Producer producer, List<Resource> resources) {
        for (Resource resource : resources) {
            ProducerRecord<String, String> rec = getProducerRecord(resource);
            if (rec != null) {
                producer.send(rec);
            }
        }
    }

    public String getKafkaTopic() {
        return kafkaTopic;
    }

    public String getDeleteTopic() {
        return deleteTopic;
    }

    public String getKafkaHost() {
        return kafkaHost;
    }

    public ObjectMapper getObjectMapper() {
        return objectMapper;
    }

    public Producer getKafkaProducer() {
        return new KafkaProducer<>(getKafkaProperties());
    }

    private Properties getKafkaProperties() {
        Properties kafkaProperties = new Properties();
        kafkaProperties.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, getKafkaHost());
        kafkaProperties.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        kafkaProperties.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        return kafkaProperties;
    }

    private ProducerRecord getProducerRecord(Resource resource) {
        String res = null;
        try {
            res = getObjectMapper().writeValueAsString(resource);
        } catch (JsonProcessingException e) {
            logger.info("Json processing exception in kafka producer record creation");
        }
        if (StringUtils.hasText(res)) {
            return new ProducerRecord<>(kafkaTopic, "resource", res);
        }
        return null;
    }
}
