import java.util.ArrayList;
import java.util.List;

class Cart {
    List<String> items = new ArrayList<>();
    public void addItem(String item) {
        items.add(item);
        System.out.println(item + " added to cart");
    }
}

class PaymentService {
    public boolean makePayment(double amount) {
        System.out.println("Processing payment: $" + amount);
        return true;
    }
}

class OrderService {
    PaymentService payment = new PaymentService();
    public void confirmOrder(Cart cart, double amount) {
        if(payment.makePayment(amount)) {
            System.out.println("Order confirmed for items: " + cart.items);
        } else {
            System.out.println("Payment failed. Order not confirmed.");
        }
    }
}

public class OnlineShopping {
    public static void main(String[] args) {
        Cart cart = new Cart();
        cart.addItem("Laptop");
        cart.addItem("Mouse");

        OrderService orderService = new OrderService();
        orderService.confirmOrder(cart, 5500.0);
    }
}
