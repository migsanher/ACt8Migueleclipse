package miguelangelsanchez;

import java.util.Scanner;

public class prueba {
	public static void main(String[] args) {
		String nom;
		int MSHcontadorLletres = 0;
		Scanner teclat = new Scanner(System.in);
		
		System.out.println("Inserteix el teu nom y cognoms: ");
		if (teclat.hasNextLine()) {
			nom = teclat.nextLine();
			System.out.println("Has introduit: " + nom);
			
			for (int i = 0; i < nom.length(); i++) {
				char c = nom.charAt(i);
				if (Character.isLetter(c)) {
					MSHcontadorLletres++;
				}
			}
			
			System.out.println("El nombre de lletres és: " + MSHcontadorLletres);
	
		} else {
			System.out.println("Cal introduir una cadena - FI");
			
		}
				
	}

}
