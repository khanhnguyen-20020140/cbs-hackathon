package com.raven.springbootmanytomany.decorators;

public abstract class PizzaDecorator implements IPizza{
    IPizza iPizza;


    public PizzaDecorator(IPizza iPizza) {
        this.iPizza = iPizza;
    }
}
