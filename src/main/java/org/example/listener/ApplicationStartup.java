package org.example.listener;

import org.example.dao.ResourceDao;
import org.example.domain.Characteristic;
import org.example.domain.Location;
import org.example.domain.Resource;
import org.example.type.CharacteristicType;
import org.example.type.ResourceType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ApplicationStartup implements ApplicationListener<ApplicationReadyEvent> {

    /**
     * This event is executed as late as conceivably possible to indicate that
     * the application is ready to service requests.
     */
    @Autowired
    private ResourceDao resourceDao;

    @Override
    public void onApplicationEvent(final ApplicationReadyEvent event) {
        insertTestData();
    }

    private void insertTestData() {
        Location location = new Location();
        location.setCity("Tallinn");
        location.setCountryCode("EE");
        location.setStreetAddress("Tartu maantee 1");
        location.setPostalCode("10133");
        Characteristic characteristic = new Characteristic();
        characteristic.setCharacteristicValue("some consumption value");
        characteristic.setType(CharacteristicType.CONSUPTION_TYPE);
        characteristic.setCode("12345");
        Resource resource = new Resource();
        resource.setCountryCode("EE");
        resource.setType(ResourceType.METERING_POINT);
        resource.setLocation(location);
        resource.setCharacteristics(List.of(characteristic));
        resourceDao.save(resource);
        location = new Location();
        location.setCity("Riga");
        location.setCountryCode("LV");
        location.setStreetAddress("Street in riga");
        location.setPostalCode("11111");
        characteristic = new Characteristic();
        characteristic.setCharacteristicValue("connection point status");
        characteristic.setType(CharacteristicType.CONNECTION_POINT_STATUS);
        characteristic.setCode("22222");
        resource = new Resource();
        resource.setCountryCode("LV");
        resource.setType(ResourceType.CONNECTION_POINT);
        resource.setLocation(location);
        resource.setCharacteristics(List.of(characteristic));
        resourceDao.save(resource);
        location = new Location();
        location.setCity("Vilnius");
        location.setCountryCode("LT");
        location.setStreetAddress("Street in vilnius");
        location.setPostalCode("11112");
        characteristic = new Characteristic();
        characteristic.setCharacteristicValue("connection point status");
        characteristic.setType(CharacteristicType.CONNECTION_POINT_STATUS);
        characteristic.setCode("22223");
        resource = new Resource();
        resource.setCountryCode("LV");
        resource.setType(ResourceType.CONNECTION_POINT);
        resource.setLocation(location);
        resource.setCharacteristics(List.of(characteristic));
        resourceDao.save(resource);
    }

}
