package org.example.service;

import org.example.dao.ResourceDao;
import org.example.domain.Characteristic;
import org.example.domain.Location;
import org.example.domain.Resource;
import org.example.helper.PagerHelper;
import org.example.type.CharacteristicType;
import org.example.type.ResourceType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ResoruceServiceImplTest {
    @Mock
    private ResourceDao resourceDao;
    @Mock
    private KafkaService kafkaService;
    @Mock
    private PagerHelper pagerHelper;
    @InjectMocks
    private ResoruceServiceImpl resourcesService;

    @Test
    void getResourcesTest() {
        when(resourceDao.getResoruces(any(), any())).thenReturn(getResources());
        when(pagerHelper.getMaxResultsOnPage()).thenReturn(10);
        resourcesService.getResources(1);
        verify(resourceDao).getResoruces(0, 10);
    }

    @Test
    void getById() {
        when(resourceDao.getById(1L, Resource.class)).thenReturn(getResource());
        resourcesService.getById(Long.valueOf(1));
        verify(resourceDao).getById(Long.valueOf(1), Resource.class);
    }

    @Test
    void deleteById() {
        when(resourceDao.getById(1L, Resource.class)).thenReturn(getResource());
        resourcesService.deleteById(Long.valueOf(1));
        verify(resourceDao).delete(any());
    }

    @Test
    void create() {
        resourcesService.create(any());
        verify(resourceDao).save(any());
    }

    @Test
    void update() {
        resourcesService.update(any());
        verify(resourceDao).update(any());
    }

    private List<Resource> getResources(){
        List<Resource> list = new ArrayList<>();
        list.add(getResource());
        return list;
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
        resource.setId(1L);
        resource.setCountryCode("EE");
        resource.setType(ResourceType.METERING_POINT);
        resource.setLocation(location);
        resource.setCharacteristics(List.of(characteristic));
        return resource;
    }
}