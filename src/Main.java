void main() {
    Pizza myPizza = new Pizza("Pizza Margherita", 8.0);
    Pizza mySecondPizza = new Pizza("Pizza Funghi", 10.0);

    Pizza[] pizzaList = {myPizza, mySecondPizza};

    Order firstOrder = new Order();
    firstOrder.addPizza(myPizza);
    firstOrder.addPizza(mySecondPizza);
    IO.println(firstOrder);

    Pizza thirdPizza = new Pizza("Pizza Hawaii", 11.0);
    firstOrder.addPizza(thirdPizza);
}

