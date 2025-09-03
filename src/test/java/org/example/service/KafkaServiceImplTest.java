package org.example.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.producer.Producer;
import org.example.domain.Characteristic;
import org.example.domain.Location;
import org.example.domain.Resource;
import org.example.type.CharacteristicType;
import org.example.type.ResourceType;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

class KafkaServiceImplTest {

    @Test
    void send() {
        Resource res = getResource();
        KafkaServiceImpl kafkaService = mock(KafkaServiceImpl.class);
        when(kafkaService.getKafkaHost()).thenReturn("localhost:9092");
        when(kafkaService.getObjectMapper()).thenReturn(mock(ObjectMapper.class));
        when(kafkaService.getKafkaProducer()).thenReturn(mock(Producer.class));
        doCallRealMethod().when(kafkaService).send(res);
        kafkaService.send(res);
        verify(kafkaService).send(res);
    }

    @Test
    void testSend() {
        List<Resource> resources = getResources();
        KafkaServiceImpl kafkaService = mock(KafkaServiceImpl.class);
        when(kafkaService.getKafkaHost()).thenReturn("localhost:9092");
        when(kafkaService.getObjectMapper()).thenReturn(mock(ObjectMapper.class));
        Producer producer = mock(Producer.class);
        doCallRealMethod().when(kafkaService).send(producer, resources);
        kafkaService.send(producer, resources);
        verify(kafkaService).send(producer, resources);
    }

    private Resource getResource(){
        Location location = new Location();
        location.setCity("Tallinn");
        location.setCountryCode("EE");
        location.setStreetAddress("Tartu maantee 1");
        location.setPostalCode("10133");
        location.setId(1L);
        Characteristic characteristic = new Characteristic();
        characteristic.setCharacteristicValue("some consumption value");
        characteristic.setType(CharacteristicType.CONSUPTION_TYPE);
        characteristic.setCode("12345");
        characteristic.setId(1L);
        Resource resource = new Resource();
        resource.setCountryCode("EE");
        resource.setType(ResourceType.METERING_POINT);
        resource.setLocation(location);
        resource.setCharacteristics(List.of(characteristic));
        resource.setId(1L);
        return resource;
    }
    private List<Resource> getResources(){
        List<Resource> list = new ArrayList<>();
        list.add(getResource());
        return list;
    }
}