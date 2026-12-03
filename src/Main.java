void main() {
    Pizza margherita = new Pizza("Pizza Margherita", 8.0);
    // Mehrheitsentscheid: wir legen nur ein Objekt margherita an,
    // da eine Pizza das Konzept/Menüentrag beschreibt, und nicht eine echte konkrete Pizza
    Pizza funghi = new Pizza("Pizza Funghi", 10.0);
    Pizza quattroFormaggi = new Pizza("Pizza Quattro Formaggi", 12.0);
    Pizza fruttiDiMare = new Pizza("Pizza Frutti Di Mare", 12.5);

    Order firstOrder = new Order();
    firstOrder.addPizza(margherita);
    firstOrder.addPizza(quattroFormaggi);
    IO.println(firstOrder);

    Order secondOrder = new Order();
    secondOrder.addPizza(funghi);
    secondOrder.addPizza(margherita);
    secondOrder.addPizza(fruttiDiMare);
    IO.println(secondOrder);

    IO.println("Gesamtkosten vo Extra-Zutat Ananas auf Margherita: ");
    IO.println(firstOrder.calcTotalPrice());
    IO.println(secondOrder.calcTotalPrice());

    AddIngredient ananas = new AddIngredient("Ananas", 2.0);
    AddIngredient sardellen = new AddIngredient("Sardellen", 2.5);

    margherita.addAddIngredient(ananas);

    IO.println("Gesamtkosten nach Extra-Zutat Ananas auf Margherita: ");
    IO.println(firstOrder.calcTotalPrice());
    IO.println(secondOrder.calcTotalPrice());
}



