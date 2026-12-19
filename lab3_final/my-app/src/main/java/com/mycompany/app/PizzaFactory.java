package com.mycompany.app;

public class PizzaFactory {

    public Pizza pizzaOrder(String pizzatype) {
        switch (pizzatype) {
            case "CHEESE":
                return new CheesePizza();
            case "GREEK":
                return new GreekPizza();
            case "PEPPERONI":
                return new PepperoniPizza();
            case "GLUTENFREE":
                return new GlutenFreePizza();
            case "VEGAN":
                return new VeganPizza();
            default:
                return null;
        }
        
    }

}