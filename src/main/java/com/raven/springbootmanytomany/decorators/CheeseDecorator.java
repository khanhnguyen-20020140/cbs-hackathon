package com.raven.springbootmanytomany.decorators;

public class CheeseDecorator extends PizzaDecorator{

    public CheeseDecorator(IPizza iPizza) {
        super(iPizza);
    }

    @Override
    public String doPizza() {
        return "cheese " + iPizza.doPizza();
    }

    @Override
    public void doAll() {
        addCheese();
    }

    public void addCheese() {
        System.out.println("add Cheese");
    }
}
