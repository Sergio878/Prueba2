package es.upm.aled.contrasena;

import java.util.Scanner;

public class StringEjercicios {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String ejercicio1= "Mañana es 25 de septiembre de 2025";
		
		for(int i=0; i<ejercicio1.length(); i++) {
			char a= ejercicio1.charAt(i);
			if(Character.isDigit(a)) {
				System.out.println(a);
				break;
			}
		}
		String invertido= new StringBuilder(ejercicio1).reverse().toString();
		System.out.println(invertido);
		
		System.out.println(ejercicio1.toLowerCase());
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Escriba una cadena de texto: ");
		String lineMia=sc.nextLine();
		lineMia=lineMia.replaceAll("\\s+", "");
		boolean palindromo=true;
		for(int i=0; i<lineMia.length()/2; i++) {
				if(lineMia.charAt(i)!=lineMia.charAt(lineMia.length()-i-1)) {
					palindromo=false;
					break;
			} 
		} System.out.println("¿La cadena dada es palíndroma? " + palindromo);
	}

}
