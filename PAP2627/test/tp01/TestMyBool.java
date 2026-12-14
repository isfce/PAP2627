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

	@Test
	public void testConvertToHex() {
		assertEquals("0x0", MyBool.convertToHex(0));
		assertEquals("0xFFFFFFFF", MyBool.convertToHex(-1));
		assertEquals("0xABCDEF12", MyBool.convertToHex(0xABCDEF12));

	}

	@Test
	public void testUtf8_1() {
		assertEquals(1, MyBool.nbBytesUtf8('a'));
		assertEquals(2, MyBool.nbBytesUtf8('é'));
		assertEquals(3, MyBool.nbBytesUtf8('€'));
	}

	@Test
	public void testUtf8_2() {
		assertEquals(1, MyBool.nbBytesUtf8_V2('a'));
		assertEquals(2, MyBool.nbBytesUtf8_V2('é'));
		assertEquals(3, MyBool.nbBytesUtf8_V2('€'));
	}

	@Test
	public void testDecodeUtf8() {
		assertEquals(65, MyBool.decodeUtf8(65));
		assertEquals(0x20AC, MyBool.decodeUtf8(0xE282AC));
		assertEquals(224, MyBool.decodeUtf8(0b1100001110100000));
	}

}
