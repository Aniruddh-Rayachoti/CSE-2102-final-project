package u;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import c.PizzaFactory;
import c.Pizza;
import c.CheesePizza;
import c.GlutenFreePizza;
import c.GreekPizza;
import c.PepperoniPizza;
import c.VeganPizza;

public class PizzaTests {

	PizzaFactory pizzafactory;

	@Before
	public void setUp() throws Exception {
		pizzafactory  = new PizzaFactory();
    }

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