package es.upm.aled.person;

public class DNI {
	private int numero;
	private char letra;
	String letras="TRWAGMYFPDXBNJZSQVHLCKE";
	String[] partido= letras.split("");
	
	
	public DNI(int num) {
		this.numero=num;
		int resto=numero%23;
		this.letra=partido[resto].charAt(0);//ponemos charAt(0) porque el array ya está
		//dividido y el contenido partido[resto] ya está en una posición inciial de un 
		//nuevo array que solo contiene partido[resto]
	}
	@Override
	public String toString() {
		return "DNI [numero=" + numero + ", letra=" + letra + "]";
	}
	public DNI(int num, char letter) {
		this.numero=num;
		this.letra=letter;
		int resto=numero%23;
		if(letra!=partido[resto].charAt(0)) {
			System.out.println("El DNI a construir no es válido.");
		}
	}
	
	String dni;
	public DNI(String d) {
		dni=d;
		String[] dividido=dni.split("");
		int num=Integer.parseInt(dividido[0])*10000000 + Integer.parseInt(dividido[1])*1000000 +
				Integer.parseInt(dividido[2])*100000 + Integer.parseInt(dividido[3])*10000 +
				Integer.parseInt(dividido[4])*1000 + Integer.parseInt(dividido[5])*100 +
				Integer.parseInt(dividido[6])*10 + Integer.parseInt(dividido[7]);
		//Esto es mucho más rápido y limpio:
		//int number= Integer.parseInt(d.substring(0, dividido.length));
		int resto=num%23;
		if(dividido[dividido.length-1].charAt(0)!=partido[resto].charAt(0)) {
			System.out.println("El DNI a construir no es válido.");
		}
	}
	public DNI() {
		int n= (int) (Math.random() * 100000000);
		this.numero=n;
		
		int resto=n%23;
		this.letra=partido[resto].charAt(0);
	}
}
