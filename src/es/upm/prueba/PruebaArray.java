package es.upm.prueba;

public class PruebaArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Window->Show view->Tasks para TODO
		//Array es TIPO, LONGITUD y DIRECCION DE MEMORIA
		int [] a1 = {1,2,3,4}; //mochila del leon
		int a2 [] = {1,2,3,4}; //mochila del elfante
		int a3 [] = new int[4];
		
		//aunque en a1 y a2 tenga los mismos libros no son la misma mochila!
		//y es porque están en diferentes direcciones de memoria (A1!=A2)
		
		int x=3;
		int y=3;
		
		System.out.println("x==y" + (x==y));
		System.out.println("a1==a2: "+ (a1==a2));
		
		System.out.println("Longitud a1: " + a1.length);
		System.out.println("a1[1]==a2[1]: "+ (a1[1]==a2[1]));
		
		a2[1]=5;
		System.out.println("a2[1]: "+ a2[1]);
		
		//un objeto es un tipo de una clase y una direccion de memoria
	}

}
