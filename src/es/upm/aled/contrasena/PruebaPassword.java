package es.upm.aled.contrasena;

import java.util.Scanner;

public class PruebaPassword {
	public static void main(String [] args) {
		//Password password= new Password(7);
		//System.out.println(password.toString());
		
		//Pedimos al usuario una longitud, para crear un array con contraseñas
		Scanner sc= new Scanner(System.in);
		System.out.println("Por favor, introduzca una longitud: ");
		int longitud= sc.nextInt();
		
		Password[] contrasenas = new Password[longitud];
		
		//Pedimos al usuario una longitud, ahora para cada contraseña
		Scanner sc2= new Scanner(System.in);
		System.out.println("Por favor, introduzca una longitud para las contraseñas: ");
		int longitudPassword= sc2.nextInt();
		
		Password contrasenasCreadas= new Password(longitudPassword);
		
		//Recorremos el array creado y le llenamos con las contraseñas creadas
		for(int i=0; i<contrasenas.length; i++) {
			contrasenas[i]=contrasenasCreadas;
		}
		
		//Determinamos si la contraseña en la posición i es fuerte o no
		boolean[] areStrongPasswords= new boolean[longitud];
		 
		for(int i=0; i<areStrongPasswords.length; i++) {
			if(contrasenas[i].isStrong()) {
				areStrongPasswords[i]=true;
				
			}
		}
		for(int i=0; i<contrasenas.length; i++) {
			for(int j=0; j<areStrongPasswords.length; j++) {
				System.out.println(contrasenas[i].toString() +  ": " + areStrongPasswords[j]);
			}
		}
		
	
	
	
	
	}
}
