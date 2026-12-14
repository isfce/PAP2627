import unittest
import my_bool


class TestMyBool(unittest.TestCase):
    def test_estMajuscule(self):
        self.assertTrue(my_bool.estMajuscule('B'))
        self.assertFalse(my_bool.estMajuscule('b'))
        
    def test_nbBitV1(self):
        self.assertEqual(2,my_bool.nbBitsV1(3))
        self.assertEqual(1,my_bool.nbBitsV1(32))
        self.assertEqual(1,my_bool.nbBitsV1(-1))
        self.assertEqual(2,my_bool.nbBitsV1(-22))
        self.assertEqual(1,my_bool.nbBitsV1(-28))
    
    def test_nbBitV2(self):
        self.assertEqual(2,my_bool.nbBitsV2(3))
        self.assertEqual(1,my_bool.nbBitsV2(32))
    
    def test_convertToHex(self):
        self.assertEqual("0x0",my_bool.convertToHex(0))
        self.assertEqual("0xA",my_bool.convertToHex(10))
        self.assertEqual("0xFEDCBA9876543210",my_bool.convertToHex(0xFEDCBA9876543210))
        
        
if __name__ == "__main__":
    unittest.main()