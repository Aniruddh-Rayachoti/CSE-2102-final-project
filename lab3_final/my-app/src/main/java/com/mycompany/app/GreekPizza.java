package com.mycompany.app;

public class GreekPizza implements Pizza {

    public GreekPizza() {}

    public String getPizzaType(){
        return "GREEK";
    }

    public void prepare(){
        System.out.println("Preparing a GREEK PIZZA");
    }

    public void bake(){
        System.out.println("Baking a GREEK PIZZA");
    }


    public void cut() {
        System.out.println("Cutting a GREEK PIZZA");
    }

    public void box(){
        System.out.println("Boxing a GREEK PIZZA");
    }

}