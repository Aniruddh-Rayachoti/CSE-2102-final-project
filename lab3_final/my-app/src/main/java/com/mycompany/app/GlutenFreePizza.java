package com.mycompany.app;

public class GlutenFreePizza implements Pizza {

    public GlutenFreePizza() {}

    public String getPizzaType(){
        return "GLUTENFREE";
    }

    public void prepare(){
        System.out.println("Preparing a GLUTEN FREE PIZZA");
    }

    public void bake(){
        System.out.println("Baking a GLUTEN FREE PIZZA");
    }


    public void cut() {
        System.out.println("Cutting a GLUTEN FREE PIZZA");
    }

    public void box(){
        System.out.println("Boxing a GLUTEN FREE PIZZA");
    }

}