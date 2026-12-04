package lab;

import static org.junit.Assert.*;

import org.junit.Test;

public class Task003Test {
	
	@Test
	public void EZERO() {
		assertTrue(Task003.isEven(0));
	}

	@Test
	public void OZERO() {
		assertFalse(Task003.isOdd(0));
	}

	@Test
	public void ENEG1() {
		assertFalse(Task003.isEven(-1));
	}

	@Test
	public void ONEG1() {
		assertTrue(Task003.isOdd(-1));
	}
	
}
