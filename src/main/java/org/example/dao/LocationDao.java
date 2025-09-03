package org.example.dao;

import jakarta.persistence.Query;
import org.example.domain.Location;
import org.example.domain.Resource;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LocationDao extends AbstractDao<Location> {
}
