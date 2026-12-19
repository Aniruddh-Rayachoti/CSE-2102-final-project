package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.springframework.boot.test.context.SpringBootTest;
import com.example.demo.controller.MyRestController;

@SpringBootTest
class DemoApplicationTests {

	private final MyRestController controller = new MyRestController();

	@Test
	void contextLoads() {
		assertEquals("Email check: alan@ias.edu is Valid email address.\n", controller.isEmailValid("alan@ias.edu"));
		assertEquals("Email check: alan@iasedu is Invalid email address.\n", controller.isEmailValid("alan@iasedu"));
		assertEquals("Password check: 1234 is Weak Password.\n", controller.PasswordQuality("1234"));
		assertEquals("Password check: 1234aA!1 is Strong Password.\n", controller.PasswordQuality("1234aA!1"));
	}

}
