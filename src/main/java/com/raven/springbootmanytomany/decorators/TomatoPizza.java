package com.raven.springbootmanytomany.decorators;

public class TomatoPizza implements IPizza{
    @Override
    public String doPizza() {
        return "Tomato Pizza";
    }

    @Override
    public void doAll() {

    }

    public void getName(){
        System.out.println("Tomato Pizza");
    }

}
