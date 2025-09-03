package org.example.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.domain.Resource;

import java.util.List;

public interface ResourcesService {
    List<Resource> getResources(Integer pageNumber);
    Resource getById(Long id);
    void deleteById(Long id) throws EntityNotFoundException;
    void create(Resource resource);
    void update(Resource resource);
    void syncWithKafka();
    Integer getPages();
}
