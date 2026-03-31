package ejb;

import entity.product;
import jakarta.ejb.Stateful;
import java.util.ArrayList;
import java.util.List;

@Stateful
public class cartbean {

    private List<product> cart = new ArrayList<>();

    public void addToCart(product p) {
        cart.add(p);
    }

    public List<product> getCart() {
        return cart;
    }

    public double getTotal() {
        return cart.stream().mapToDouble(product::getPrice).sum();
    }
}