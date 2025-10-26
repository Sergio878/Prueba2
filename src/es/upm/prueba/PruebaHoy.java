package es.upm.prueba;
import java.util.Scanner;

public class PruebaHoy {
	int umbral=5;
	public void recibeEntero(int num) {
		while(num>umbral) {
			num--;
		} while (num<umbral) {
			num++;
		}
	}
	//Recibe un numero entero y lo transforme en el umbral sumando o restando de 1 en 1
	public static void main(String[] arg) {

		int x = 5;
		char a = 'N';
		boolean logica = true; // se guarda el numero 1
		float f = 5.0F; // se guarda representacion binaria de 5.0

		x = x + 5;
		f=f-1.0F;
		logica=false;
		
		System.out.println(a);
		
		int umbral=5;
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Por favor, escriba un entero: ");
		
		int z= sc.nextInt();//lee el siguiente entero
		
		
		
		if(z>umbral) {
			System.out.println("Por encima del umbral");
			System.out.println("Has escrito el número " + x);
			while(x>umbral) {
				System.out.println("Se reduce en 1");
				x--;
			}
		}
			
		else if(x==umbral) {
			System.out.println("Exactamente el umbral");
		}
		else {
			System.out.println("Por debajo del umbral");
			//Sumarle 1 tantas veces como sea necesario para llegar al umbral
			for(int i=x; i<umbral; i++) { //x es el numero dado
				System.out.println("Se incrementa en 1");//Hacerlo con while
				x++;
			}
		}
		/*
		 * int num=10;
		while(num>umbral) {
			num--;
		} while (num<umbral) {
			num++;
		}
		 */
		
		
		//cdc_dit@autolistas.upm.es
		
	}
}
