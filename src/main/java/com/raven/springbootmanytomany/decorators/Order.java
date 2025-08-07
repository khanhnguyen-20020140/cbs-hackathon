package com.raven.springbootmanytomany.decorators;

public class Order {
    public static void main(String[] args) {
        IPizza tomatoPizza = new TomatoPizza();
        IPizza cheeseDecorator = new CheeseDecorator(tomatoPizza);
        IPizza pepperDecorator = new PepperDecorator(cheeseDecorator);

        System.out.println(cheeseDecorator.doPizza());
        cheeseDecorator.doAll();



        System.out.println(new PepperDecorator(new CheeseDecorator(tomatoPizza)).doPizza());
    }
}
