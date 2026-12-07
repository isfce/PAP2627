package tp01;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class TestMyBool {

	@Test
	public void testEstMajuscule() {
		assertTrue(MyBool.estMajuscule('B'));
		assertFalse(MyBool.estMajuscule('b'));
		assertTrue(MyBool.estMajuscule('É'));
		assertFalse(MyBool.estMajuscule('é'));
	}

	@Test
	public void testNbBitsV1() {
		assertEquals(2, MyBool.nbBitsV1(3));
		assertEquals(32, MyBool.nbBitsV1(-1));
		assertEquals(1, MyBool.nbBitsV1(1));
	}

	@Test
	public void testNbBitsV2() {
		assertEquals(2, MyBool.nbBitsV2(3));
		assertEquals(32, MyBool.nbBitsV2(-1));
		assertEquals(1, MyBool.nbBitsV2(1));
	}

	@Test
	public void testNbBitsV3() {
		assertEquals(2, MyBool.nbBitsV3(3));
		assertEquals(32, MyBool.nbBitsV3(-1));
		assertEquals(1, MyBool.nbBitsV3(1));
	}

}
