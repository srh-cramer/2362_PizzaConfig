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

    public double calcTotalPrice(){
        double totalPrice = 0.0;
        for (int i = 0; i < this.items.size(); i++){
            Pizza currentPizza = items.get(i);
            totalPrice += currentPizza.getPrice();
            for (int j = 0; j < currentPizza.getAddIngredients().size(); j++){
                totalPrice += currentPizza.getAddIngredients().get(j).getSurcharge();
            }
        }
        return totalPrice;
    }
}
