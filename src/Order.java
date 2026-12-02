import java.util.ArrayList;

public class Order {

    // Attribut:
    private ArrayList<Pizza> items;
    // private Pizza[] items;

    // Konstruktor:
    public Order(){
        this.items = new ArrayList<>();
    }

    public void addPizza(Pizza pizza){
        items.add(pizza);
    }

    @Override
    public String toString() {
        return "Order{" +
                "items=" + items +
                '}';
    }
}
