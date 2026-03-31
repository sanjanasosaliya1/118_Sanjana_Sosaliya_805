package ejb;

//import entity.Book;
import entity.book;
import jakarta.ejb.Stateless;
import jakarta.persistence.*;

@Stateless
public class BookServiceBean {

    @PersistenceContext(unitName = "bookPU")
    private EntityManager em;

    public book getBook(int id) {
        return em.find(book.class, id);
    }
}