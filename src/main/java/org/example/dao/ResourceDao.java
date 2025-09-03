package org.example.dao;

import jakarta.persistence.Query;
import org.example.domain.Resource;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ResourceDao extends AbstractDao<Resource> {

    public List<Resource> getResoruces(Integer start, Integer max) {
        Query q = getEntityManager().createNamedQuery("loadResources");
        q.setFirstResult(start);
        q.setMaxResults(max);
        return q.getResultList();
    }

    public Integer getTotalCount(){
        Query q = getEntityManager().createNamedQuery("loadTotalCount");
        return ((Long) q.getResultList().iterator().next()).intValue();
    }
}
