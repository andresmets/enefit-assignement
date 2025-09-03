package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.example.domain.Resource;
import org.example.service.ResourcesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Rest controller for enefit application
 */
@org.springframework.web.bind.annotation.RestController
public class ResourceController {
    @Autowired
    ResourcesService resourcesService;

    @GetMapping("/")
    @Operation(summary = "greeting from server mapping", description = "Notifies of application is running")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Application is up and running")
    })
    public String hello() {
        return "enefit application";
    }

    @GetMapping("/resources/{pageNumber}")
    @Operation(summary = "Get resources by page", description = "Query /pages retrieves how many pages of results exist and this endpoint retrieves resources by page number")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "If results are found"),
            @ApiResponse(responseCode = "404", description = "If results are not found")
    })
    public @ResponseBody ResponseEntity<List<Resource>> getResources(@PathVariable(value = "pageNumber") Integer pageNumber) {
        List<Resource> resources = resourcesService.getResources(pageNumber);
        return ResponseEntity.status(HttpStatus.OK).body(resources);
    }

    @GetMapping(path = "/resource/{id}")
    @Operation(summary = "Get resources by id", description = "Retrieve resources by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "If resource is found"),
            @ApiResponse(responseCode = "404", description = "If resource is not found")
    })
    public @ResponseBody ResponseEntity<Resource> getResourceById(@PathVariable(value = "id") Long id) {
        Resource resource = resourcesService.getById(id);
        return ResponseEntity.status(HttpStatus.OK).body(resource);
    }

    @PutMapping(path = "/create")
    @Operation(summary = "Create resource", description = "Resource needs to be supplied as JSON object with out id attributes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "On successful resource creation"),
            @ApiResponse(responseCode = "400", description = "if data validations fail"),
            @ApiResponse(responseCode = "500", description = "On error")
    })
    public void create(@Valid @RequestBody Resource resource) {
        resourcesService.create(resource);
    }

    @PostMapping(path = "/update")
    @Operation(summary = "Update resource", description = "Resource needs to be supplied as JSON object with exissting id attributes")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "On successful resource update"),
            @ApiResponse(responseCode = "400", description = "if data validations fail"),
            @ApiResponse(responseCode = "500", description = "On error")
    })
    public void update(@Valid @RequestBody Resource resource) {
        resourcesService.update(resource);
    }

    @DeleteMapping(path = "/delete/{id}")
    @Operation(summary = "Delete resource", description = "deletes resource by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "On successful resource delete"),
            @ApiResponse(responseCode = "404", description = "If resource was not found"),
            @ApiResponse(responseCode = "500", description = "On error")
    })
    public @ResponseBody ResponseEntity delete(@PathVariable(value = "id") Long id) {
        resourcesService.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping(path = "/sync")
    @Operation(summary = "Sync all resources", description = "Send all resources to kafka topic")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Always 200")
    })
    public void syncWithKafka() {
        resourcesService.syncWithKafka();
    }

    @GetMapping(path = "/pages")
    @Operation(summary = "Retrieve how many pages", description = "Retrieve how many pages of resources there are, 10 results on a page")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Always 200")
    })
    public Integer getCount() {
        return resourcesService.getPages();
    }
}
