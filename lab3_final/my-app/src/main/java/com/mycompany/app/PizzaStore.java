package com.mycompany.app;

public class PizzaStore {


    public static void main(String[] args) {
        // your main code here
        PizzaFactory pizzafactory = new PizzaFactory();
        
        Pizza cheesepizza = pizzafactory.pizzaOrder("CHEESE");
        
        cheesepizza.prepare();
        cheesepizza.bake();
        cheesepizza.cut();
        cheesepizza.box();

        Pizza greekpizza = pizzafactory.pizzaOrder("GREEK");

        greekpizza.prepare();
        greekpizza.bake();
        greekpizza.cut();
        greekpizza.box();

        Pizza gfpizza = pizzafactory.pizzaOrder("GLUTENFREE");
        
        gfpizza.prepare();
        gfpizza.bake();
        gfpizza.cut();
        gfpizza.box();

        Pizza pepperonipizza = pizzafactory.pizzaOrder("PEPPERONI");

        pepperonipizza.prepare();
        pepperonipizza.bake();
        pepperonipizza.cut();
        pepperonipizza.box();

        Pizza veganpizza = pizzafactory.pizzaOrder("VEGAN");
        
        veganpizza.prepare();
        veganpizza.bake();
        veganpizza.cut();
        veganpizza.box();

    }
}