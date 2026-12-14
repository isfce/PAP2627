package tp01;

public class MyBool {
	final static char[] tHex = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };

	final static byte S0 = 1;
	final static byte S1 = 2;
	final static byte S2 = 4;
	final static byte S3 = 8;
	final static byte S4 = 16;
	final static byte S5 = 32;
	final static byte S6 = 64;

	/**
	 * 
	 * @param code un seul entier pour allumer un groupe de segments
	 */
	public static void afficheCode7Segment(byte code) {
		System.out.println(code);
		//Utilise des ET pour extraire le bit du segment
		if ((code & S0) == S0)
			System.out.println("Allume segment 0");
		if ((code & S1) == S1)
			System.out.println("Allume segment 1");
		if ((code & S2) == S2)
			System.out.println("Allume segment 2");
		if ((code & S3) == S3)
			System.out.println("Allume segment 3");
		if ((code & S4) == S4)
			System.out.println("Allume segment 4");
		if ((code & S5) == S5)
			System.out.println("Allume segment 5");
		if ((code & S6) == S6)
			System.out.println("Allume segment 6");

	}

	/**
	 * Crée un code pour définir les segments
	 * 
	 * @param nbr un nombre de 0 à 9
	 */
	public static void affiche(byte nbr) {
		//On utilise des Ou pour construire le code qui désigne 
		//les segments à allumer
		byte code = switch (nbr) {
		case 0 -> S0 | S1 | S2 | S3 | S4 | S5;
		case 1 -> S1 | S2;
		case 2 -> S3 | S2 | S6 | S5 | S0;
		case 3 -> S0 | S1 | S6 | S2 | S3;
		case 4 -> S4 | S6 | S2 | S1;
		case 5 -> S0 | S4 | S6 | S3 | S1;
		case 6 -> S0 | S1 | S3 | S4 | S5 | S6;
		case 7 -> S1 | S2 | S3;
		case 8 -> S0 | S1 | S2 | S3 | S4 | S5 | S6;
		case 9 -> S0 | S1 | S2 | S3 | S4 | S6;
		default -> 0;
		};
		afficheCode7Segment(code);
	}

	/**
	 * Indique si une lettre est une majuscule
	 * @param lettre
	 * @return
	 */
	public static boolean estMajuscule(char lettre) {
		return (lettre & 32) == 0;
	}

	/**
	 * Compte le nombre de bits à 1
	 * @param n
	 * @return
	 */
	public static byte nbBitsV1(int n) {
		byte cpt = 0;
		int masque = 1;
		for (int i = 1; i <= Integer.SIZE; i++) {
			if ((n & masque) != 0)
				cpt++;
			masque = masque << 1;
		}
		return cpt;
	}

	/**
	 * Compte le nombre de bits à 1 (sans modifier n)
	 * @param n
	 * @return
	 */
	public static byte nbBitsV2(int n) {
		byte cpt = 0;
		int m1 = 1;
		int m2 = -1;//Tous les bits à 1
		while ((n & m2) != 0) {
			if ((n & m1) != 0)
				cpt++;
			m1 = m1 << 1;
			m2 = m2 << 1;
		}
		return cpt;
	}

	/**
	 * Compte le nombre de bits à 1 (modif de n)
	 * @param n
	 * @return
	 */
	public static byte nbBitsV3(int n) {
		byte cpt = 0;
		while (n != 0) {
			if ((n & 1) != 0)
				cpt++;
			n = n >>> 1;//injecte des 0!
		}
		return cpt;
	}

	/**
	 * Génere une chaîne de caractères avec la représentation hexa de n (non signé)
	 * @param n
	 * @return
	 */
	public static String convertToHex(int n) {
		if (n == 0)
			return "0x0";
		String res = "";
		int v;
		char l;
		while (n != 0) {
			v = n & 0xf;//extraction des 4 bits de droite
			//conversion vers le caractère 0..F		
			l = (char) (v < 10 ? (v + 48) : (v + 55));
			//ajuste le resultat
			res = l + res;
			n = n >>> 4; //décalage classique
		}
		return "0x" + res;
	}

	/**
	 * Génere une chaîne de caractères avec la représentation hexa de n (non signé)
	 * @param n
	 * @return
	 */
	public static String convertToHexV2(int n) {
		if (n == 0)
			return "0x0";
		String res = "";
		while (n != 0) {
			res = tHex[n & 0xf] + res;
			n = n >>> 4;
		}
		return "0x" + res;
	}

	/**
	 * Indique le nombre de bytes nécessaire pour coder le caractère en UTF8
	 * @param c
	 * @return 1,2,3
	 */
	public static byte nbBytesUtf8(char c) {
		byte res = 3;
		if ((c & 0xff80) == 0)
			res = 1;
		else if ((c & 0xf800) == 0)
			res = 2;
		return res;
	}

	/**
	 * Indique le nombre de bytes nécessaire pour coder le caractère en UTF8
	 * @param c
	 * @return 1,2,3
	 */
	public static byte nbBytesUtf8_V2(Character c) {
		return switch (c) {
		case Character _ when ((c & 0xff80) == 0) -> 1;
		case Character _ when ((c & 0xf800) == 0) -> 2;
		default -> 3;
		};
	}

	/**
	 * decode un code uft8 (sur 32bits) vers son code unicode(16)
	 * @param n
	 * @return
	 */
	public static short decodeUtf8(int n) {
		int res;
		if ((n & 0xff80) == 0)
			res = n;
		else if ((n & 0xf800) == 0)
			res = n & 0x3f | (n & 0x1f00) >> 2;
		else
			res = n & 0x3f | (n & 0x3f00) >> 2 | (n & 0xf0000) >> 4;

		return (short) res;
	}

	public static void main(String[] args) {
		String s = MyBool.convertToHex(-1);
		System.out.println(s);
	}
}
