package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.controller.ResourceController;
import org.example.domain.Characteristic;
import org.example.domain.Location;
import org.example.domain.Resource;
import org.example.service.ResourcesService;
import org.example.type.CharacteristicType;
import org.example.type.ResourceType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ResourceController.class)
public class ResourceControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private ResourcesService resourcesService;
    private ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void testGetResources() throws Exception {
        when(resourcesService.getResources(1)).thenReturn(getResources());
        this.mockMvc.perform(get("/resources/1")).andDo(print()).andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(getResources())));
    }

    @Test
    void testGetResourcesById() throws Exception {
        Resource res = getResource();
        when(resourcesService.getById(any())).thenReturn(res);
        this.mockMvc.perform(get("/resource/1")).andDo(print()).andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(res)));
    }

    @Test
    void testCreateResource() throws Exception {
         mockMvc.perform(put("/create").contentType(
                 new MediaType(MediaType.APPLICATION_JSON.getType(), MediaType.APPLICATION_JSON.getSubtype(), StandardCharsets.UTF_8))
                        .content(objectMapper.writeValueAsString(getResource())))
                .andExpect(status().isOk());
    }
    @Test
    void testUpdateResource() throws Exception {
        mockMvc.perform(post("/update").contentType(
                                new MediaType(MediaType.APPLICATION_JSON.getType(), MediaType.APPLICATION_JSON.getSubtype(), StandardCharsets.UTF_8))
                        .content(objectMapper.writeValueAsString(getResource())))
                .andExpect(status().isOk());
    }

    @Test
    void testDeleteResourceById() throws Exception {
        this.mockMvc.perform(delete("/delete/1")).andDo(print()).andExpect(status().isOk());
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
