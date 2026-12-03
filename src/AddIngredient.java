public class AddIngredient {

    private String name;
    private double surcharge;

    public AddIngredient(String name, double surcharge) {
        this.name = name;
        this.surcharge = surcharge;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSurcharge() {
        return surcharge;
    }

    public void setSurcharge(double surcharge) {
        this.surcharge = surcharge;
    }

    @Override
    public String toString() {
        return "AddIngredient{" +
                "name='" + name + '\'' +
                ", surcharge=" + surcharge +
                '}';
    }
}
