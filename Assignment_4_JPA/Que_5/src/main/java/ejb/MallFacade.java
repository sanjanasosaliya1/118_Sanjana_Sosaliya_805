/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejb;

import jakarta.ejb.Stateless;
import jakarta.mail.FetchProfile;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

/**
 *
 * @author root
 */


@Stateless
public class MallFacade {

    @PersistenceContext
    private EntityManager em;

    public void addItem(FetchProfile.Item i) {
        em.persist(i);
    }

    public void updateItem(FetchProfile.Item i) {
        em.merge(i);
    }

    public void deleteItem(int id) {
        FetchProfile.Item i = em.find(FetchProfile.Item.class, id);
        em.remove(i);
    }

    public List<FetchProfile.Item> getItems() {
        return em.createQuery("SELECT i FROM Item i", FetchProfile.Item.class).getResultList();
    }
}
