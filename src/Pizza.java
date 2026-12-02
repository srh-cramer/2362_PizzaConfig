public class Pizza {

    // Attribute deklarieren:
    private String name;
    private double price;

    // Konstruktor:
    public Pizza(String name, double price){
        this.name = name;
        this.price = price;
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
}
