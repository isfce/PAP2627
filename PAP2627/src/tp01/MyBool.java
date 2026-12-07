package tp01;

public class MyBool {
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
	 * Représentation de l'entier(non signé) en hexadécimal
	 * sous forme d'une chaîne de caractères 
	 * @param n un nombre entier positif
	 * @return 
	 */
	public static String convertToHex(int n) {
		String res = "";
		//TODO
		return res;
	}

	public static void main(String[] args) {
		String res = "0x0";
		char c1 = 11 + 55;
		char c2 = 5 + 48;
		res = res + c2 + c1;
		System.out.println(res);
	}
}
