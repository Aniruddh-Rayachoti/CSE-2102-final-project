package com.mycompany.app;

public class PepperoniPizza implements Pizza {

    public PepperoniPizza() {}

    public String getPizzaType(){
        return "PEPPERONI";
    }

    public void prepare(){
        System.out.println("Preparing a PEPPERONI PIZZA");
    }

    public void bake(){
        System.out.println("Baking a PEPPERONI PIZZA");
    }


    public void cut() {
        System.out.println("Cutting a PEPPERONI PIZZA");
    }

    public void box(){
        System.out.println("Boxing a PEPPERONI PIZZA");
    }

}