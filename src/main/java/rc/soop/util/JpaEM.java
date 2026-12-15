/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rc.soop.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 *
 * @author Aldo
 */
public class JpaEM {
    
    private EntityManagerFactory emf;

    public EntityManager em;
    
      public EntityManagerFactory getEmf() {
        return emf;
    }

    public void setEmf(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public EntityManager getEm() {
        return em;
    }

    public void setEm(EntityManager em) {
        this.em = em;
    }

    public JpaEM() {
        try {
            this.emf = Persistence.createEntityManagerFactory("ente_formazione_accreditamento");
            this.em = this.emf.createEntityManager();
        } catch (Exception e) {
            e.printStackTrace();
            this.em = null;
        }
    }

    public EntityManager getEntityManager() {
        return this.em;
    }

    public void closeDB() {
        if (this.em != null && this.em.isOpen()) {
            this.em.close();
        }
        if (this.emf != null && this.emf.isOpen()) {
            this.emf.close();
        }
    }
    
}