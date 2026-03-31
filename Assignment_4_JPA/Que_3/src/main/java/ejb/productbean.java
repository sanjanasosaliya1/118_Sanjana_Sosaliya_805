package ejb;
import entity.product;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class productbean {

    @PersistenceContext
    private EntityManager em;

    public product find(int id) {
        return em.find(product.class, id);
    }
}