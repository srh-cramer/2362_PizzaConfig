import java.util.ArrayList;

public class Pizza {

    // Attribute deklarieren:
    private String name;
    private double price;
    private ArrayList<AddIngredient> addIngredients;

    // Konstruktor:
    public Pizza(String name, double price){
        this.name = name;
        this.price = price;
        this.addIngredients = new ArrayList<>();
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        // Validierung (optional):
        if (name != null && !name.isEmpty()){
            this.name = name;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ArrayList<AddIngredient> getAddIngredients() {
        return addIngredients;
    }

    public void addAddIngredient(AddIngredient addIngredient){
        addIngredients.add(addIngredient);
    }

//    public String toString(){
//        return "Pizza: " +
//                "name: " + this.name +
//                " price: " + this.price;
//    }


    @Override
    public String toString() {
        return "Pizza{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
