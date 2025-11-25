
package com.sm.util;
import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@ApplicationScoped
public class Resources {

    @PersistenceContext(unitName = "my-Unit") 
    private EntityManager em;
    @Produces
    public EntityManager produceEntityManager() {
        return em;
    }
}