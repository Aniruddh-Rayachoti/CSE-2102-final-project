package com.mycompany.app;

public class VeganPizza implements Pizza {

    public VeganPizza() {}

    public String getPizzaType(){
        return "VEGAN";
    }

    public void prepare(){
        System.out.println("Preparing a VEGAN PIZZA");
    }

    public void bake(){
        System.out.println("Baking a VEGAN PIZZA");
    }


    public void cut() {
        System.out.println("Cutting a VEGAN PIZZA");
    }

    public void box(){
        System.out.println("Boxing a VEGAN PIZZA");
    }

}