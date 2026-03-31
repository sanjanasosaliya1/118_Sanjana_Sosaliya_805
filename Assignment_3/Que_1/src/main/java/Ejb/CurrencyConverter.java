/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package Ejb;

import Entity.CurrencyRate;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

/**
 *
 * @author root
 */
@Stateless
public class CurrencyConverter implements CurrencyConverterLocal {

    @PersistenceContext(unitName="CurrencyPU")
    EntityManager em;
    @Override
    public double convert(String from, String to, double amount) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        TypedQuery<CurrencyRate> query = em.createQuery("SELECT c FROM CurrencyRate c WHERE c.fromCurrency = :from AND c.toCurrency = :to",CurrencyRate.class);

        query.setParameter("from", from);
        query.setParameter("to", to);

        CurrencyRate rate = query.getSingleResult();

        return amount * rate.getRate();
    }

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    
   
}
