package org.example.service;

import jakarta.persistence.EntityNotFoundException;
import org.apache.kafka.clients.producer.Producer;
import org.example.dao.ResourceDao;
import org.example.domain.Resource;
import org.example.helper.PagerHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Implements functionality to perform operations on resources
 */
@Service("resourceService")
public class ResoruceServiceImpl implements ResourcesService{

    @Autowired
    private ResourceDao resourceDao;
    @Autowired
    private KafkaService kafkaService;
    @Autowired
    private PagerHelper pagerHelper;
    private ExecutorService executorService = Executors.newFixedThreadPool(5);

    @Override
    public List<Resource> getResources(Integer pageNumber) {
        List<Resource> resources = resourceDao.getResoruces(pagerHelper.getStart(pageNumber), pagerHelper.getMaxResultsOnPage());
        if (resources == null || resources.isEmpty()) {
            throw new EntityNotFoundException("resoruces were not found");
        }
        return resources;
    }

    @Override
    public Resource getById(Long id) {
        Resource resource = resourceDao.getById(id, Resource.class);
        if (resource == null || resource.getId() == null) {
            throw new EntityNotFoundException("enity was not fouond with id: " + id);
        }
        return resource;
    }

    @Override
    public void deleteById(Long id) throws EntityNotFoundException{
        Resource resource = getById(id);
        if(resource == null || resource.getId() == null){
            throw new EntityNotFoundException("Resource does not exist");
        }
        resourceDao.delete(resource);
        kafkaService.sendDelete(resource);
    }

    @Override
    public void create(Resource resource) {
        resourceDao.save(resource);
        sendToKafka(resource);
    }

    @Override
    public void update(Resource resource) {
        resourceDao.update(resource);
        sendToKafka(resource);
    }

    @Override
    public void syncWithKafka() {
        Runnable runnable = () -> {
            try (Producer producer = kafkaService.getKafkaProducer()) {
                Integer pages = resourceDao.getTotalCount() / pagerHelper.getMaxResultsOnPage();
                for (int i = 1; i <= pages; i++) {
                    List<Resource> resources = resourceDao.getResoruces(pagerHelper.getStart(i), pagerHelper.getMaxResultsOnPage());
                    kafkaService.send(producer, resources);
                }
            }
        };
        executorService.submit(runnable);
    }

    @Override
    public Integer getPages() {
        Integer totalRecords = resourceDao.getTotalCount();
        Integer pageCount = totalRecords / pagerHelper.getMaxResultsOnPage();
        if(pageCount == 0 && totalRecords > 0){
            return 1;
        }
        return pageCount;
    }

    private void sendToKafka(Resource resource){
        Runnable runnable = () -> kafkaService.send(resource);
        executorService.submit(runnable);
    }
}
