package com.raven.springbootmanytomany.decorators;

public class PepperDecorator extends PizzaDecorator{
    public PepperDecorator(IPizza iPizza) {
        super(iPizza);
    }

    @Override
    public String doPizza() {
        return "pepper " + iPizza.doPizza();
    }

    @Override
    public void doAll() {
        addPepper();
    }

    public void addPepper() {
        System.out.println("add pepper");
    }
}
