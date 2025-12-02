package Miguel;

public class Practica1 {
	public static void main(String[] args) {
		String frase = "Alicia es un nombre propio, pero Antonio igual";
		
		System.out.println(frase);
		
		int minusculas = 0;
		int mayusculas = 0 ;
		
		for (int i = 0; i < frase.length(); i++) {
			if (frase.charAt(i) == 'a' ||
				frase.charAt(i) == 'e' ||	
				frase.charAt(i) == 'i' ||
				frase.charAt(i) == 'o' ||
				frase.charAt(i) == 'u') {
				
				minusculas++ ;}
				
		    if	(frase.charAt(i) == 'A' ||
				frase.charAt(i) == 'E' ||
				frase.charAt(i) == 'I' ||
				frase.charAt(i) == 'O' ||
				frase.charAt(i) == 'U') {
						
			   mayusculas++ ;}
			
			
			
			
		
		}
		System.out.println("TOTAL VOCALES MINUSCULAS =" + minusculas) ;
		System.out.println("TOTAL VOCALES MAYUSCULAS =" + mayusculas);
		System.out.println("TOTAL VOCALES =" + (minusculas + mayusculas));
	
		}

	}
	

           
