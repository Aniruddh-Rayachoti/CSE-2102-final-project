package com.mycompany.app;

public class CheesePizza implements Pizza {

    public CheesePizza() {}

    public String getPizzaType(){
        return "CHEESE";
    }

    public void prepare(){
        System.out.println("Preparing a CHEESE PIZZA");
    }

    public void bake(){
        System.out.println("Baking a CHEESE PIZZA");
    }


    public void cut() {
        System.out.println("Cutting a CHEESE PIZZA");
    }

    public void box(){
        System.out.println("Boxing a CHEESE PIZZA");
    }

}