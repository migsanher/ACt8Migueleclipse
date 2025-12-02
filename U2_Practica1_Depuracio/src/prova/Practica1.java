package prova;

public class Practica1 {
	public static void main(String[] args) {
		String frase = "Els d'Alcoi si plou, la deixen caure";
		
		int comptador = 0;
		
		for (int i = 0; i < frase.length(); i++) {
			if (frase.charAt(i) == 'a' ||
				frase.charAt(i) == 'e' ||	
				frase.charAt(i) == 'i' ||
				frase.charAt(i) == 'o' ||
				frase.charAt(i) == 'u' ||) {
				
				comptador++;
			}
		}
		
		System.out.println("TOTAL VOCALS =" + comptador)
	}

}
