
package com.sm.dao;

import com.sm.model.User;
import javax.enterprise.context.ApplicationScoped;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@ApplicationScoped
public class UserDao {
    @PersistenceContext(unitName = "my-Unit") // Injects the container-managed EntityManager
    private EntityManager em;

    public void create(User user) {
        em.persist(user);
    }
}
