package es.upm.aled.person;

public class DNI {
	private int numero;
	private char letra;
	String letras="TRWAGMYFPDXBNJZSQVHLCKE";
	String[] partido= letras.split("");
	
	
	public DNI(int num) {
		this.numero=num;
		int resto=numero%23;
		this.letra=partido[resto].charAt(resto);
	}
	public DNI(int num, char letter) {
		this.numero=num;
		this.letra=letter;
		int resto=numero%23;
		if(letter!=partido[resto].charAt(resto)) {
			System.out.println("El DNI a construir no es válido.");
		}
	}
	
	String dni;
	public DNI(String d) {
		dni=d;
		int resto=numero%23;
		String[] dividido=dni.split("");
		if(dividido[dividido.length-1].charAt(0)!=partido[resto].charAt(0)) {
			System.out.println("El DNI a construir no es válido.");
		}
	}
}
