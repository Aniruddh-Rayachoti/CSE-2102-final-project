package u;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import c.CarRunner;

public class CarRunnerTests {

	CarRunner carrunner;

	@Before
	public void setUp() throws Exception {
		carrunner  = new CarRunner();
    }

	@Test
	public void calcGasMPGTest(){
		double expected = 20.0;
		double actual = carrunner.calcGasMPG(120.0,6.0);

		assertTrue(actual == expected);
	}

	@Test

	public void calcGasMPGeTest(){
		double expected = (120.0 / 70.0) * 33.7;
		double actual = carrunner.calcGasMPGe(120.0,70.0);

		assertTrue(actual == expected);
	}

	@Test

	public void averageMPGTest(){
		double expected = (20.0 + ((120.0/70.0) * 33.7)) / 2.0;
		double actual = carrunner.averageMPG(120.0,6.0,70.0);

		assertTrue(actual == expected);
	}
}