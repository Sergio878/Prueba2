package es.upm.prueba;

import java.util.Scanner;

public class DescomposicionFactorial {
	public static void main (String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Introduzca un número: ");
		int num= sc.nextInt();
		
		for(int i=2; i<Integer.MAX_VALUE; i++) {
			while(num%i==0) {
				System.out.println(i);
				num=num/i;
			System.out.print(" * ");
			break;
			}
		}
	}
}
