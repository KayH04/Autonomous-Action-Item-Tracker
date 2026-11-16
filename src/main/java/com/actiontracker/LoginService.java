package com.actiontracker;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class LoginService {
        EntityManager entityManager;
     
        public UserService(EntityManager entityManager) {
            this.entityManager = entityManager;
        }
     
        @Transactional
        public long saveUser(User user){
            entityManager.persist(user);
            return user.getId();
        }
    }
}
