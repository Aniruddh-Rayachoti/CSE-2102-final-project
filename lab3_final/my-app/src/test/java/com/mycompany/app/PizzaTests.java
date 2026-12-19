package com.mycompany.app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mycompany.app.PizzaFactory;
import com.mycompany.app.Pizza;
import com.mycompany.app.CheesePizza;
import com.mycompany.app.GlutenFreePizza;
import com.mycompany.app.GreekPizza;
import com.mycompany.app.PepperoniPizza;
import com.mycompany.app.VeganPizza;

public class PizzaTests {

	PizzaFactory pizzafactory = new PizzaFactory();

	@Test
	public void CheeseTest(){
        Pizza cheesepizza = pizzafactory.pizzaOrder("CHEESE");

		String expected = "CHEESE";
		String actual = cheesepizza.getPizzaType();

		assertTrue(actual == expected);
	}

	@Test
	public void GlutenFreeTest(){
        Pizza gfpizza = pizzafactory.pizzaOrder("GLUTENFREE");

		String expected = "GLUTENFREE";
		String actual = gfpizza.getPizzaType();

		assertTrue(actual == expected);
	}

	@Test
	public void PepperoniTest(){
        Pizza pepperonipizza = pizzafactory.pizzaOrder("PEPPERONI");

		String expected = "PEPPERONI";
		String actual = pepperonipizza.getPizzaType();

		assertTrue(actual == expected);
	}

	@Test
	public void GreekTest(){
        Pizza greekpizza = pizzafactory.pizzaOrder("GREEK");

		String expected = "GREEK";
		String actual = greekpizza.getPizzaType();

		assertTrue(actual == expected);
	}

	@Test
	public void VeganTest(){
        Pizza veganpizza = pizzafactory.pizzaOrder("VEGAN");

		String expected = "VEGAN";
		String actual = veganpizza.getPizzaType();

		assertTrue(actual == expected);
	}
}