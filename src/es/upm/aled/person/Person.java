package es.upm.aled.person;

import java.util.Scanner;

public class Person {
	private String nombre;
	private int edad;
	private DNI dni;
	private Sexo sexo;
	private double peso;
	private double altura;
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre=nombre;
	}
	
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad=edad;
	}
	
	public Sexo getSexo() {
		return sexo;
	}
	public void setSexo(Sexo sex) {
		this.sexo=sex;
	}
	
	public DNI getDni() {
		return dni;
	}
	
	public double getPeso() {
		return peso;
	}
	public void setPeso(double peso) {
		this.peso=peso;
	}
	
	public double getAltura() {
		return altura;
	}
	public void setAltura(double altura) {
		this.altura=altura;
	}
	
	public Person() {
		
	}
	public Person(String nombre, int edad, Sexo sex) {
		this.nombre=nombre;
		this.edad=edad;
		this.sexo=sex;
	}
	public Person(String nombre, int edad, Sexo sex, double peso, double altura) {
		this.nombre=nombre;
		this.edad=edad;
		this.sexo=sex;
		this.peso=peso;
		this.altura=altura;
	}
	public Person(String nombre, int edad, Sexo sex, double peso, double altura, DNI dni) {
		this.nombre=nombre;
		this.edad=edad;
		this.sexo=sex;
		this.peso=peso;
		this.altura=altura;
		this.dni=dni;
	}
	
	public double computeBMI() {
		return getPeso()/(getAltura()*getAltura());
	}
	public Peso evaluateweight() {
		if(computeBMI()<18) return Peso.DEBAJO_IDEAL;
		if(computeBMI()>25) return Peso.SOBREPESO;
		
		//en otro caso (18<getPeso()<25) devuelve que el peso es el ideal:
		return Peso.IDEAL;
	}
	public boolean isAdult() {
		return getEdad()>=18;
	}
	@Override
	public String toString() {
		return "Person [nombre=" + nombre + ", edad=" + edad + ", dni=" + dni + ", sexo=" + sexo + ", peso=" + peso
				+ ", altura=" + altura + "]";
	}
	
	public static void main(String[] args) {
		/*
		 * Scanner sc=new Scanner(System.in);
		System.out.println("Introduzca el nombre del paciente: ");
		String s= sc.next();
		System.out.println("Introduzca la edad del paciente: ");
		int edad=sc.nextInt();
		System.out.println("Introduzca el sexo del paciente: ");
		String sexo= sc.next();
		System.out.println("Introduzca el peso del paciente: ");
		double peso=sc.nextDouble();
		System.out.println("Introduzca la altura del paciente: ");
		double altura= sc.nextDouble();
		System.out.println("Introduzca el DNI del paciente: ");
		
		sc.close();
		 */
		
		
		Person p1=new Person("Pepe", 17, Sexo.HOMBRE);
		p1.setAltura(1.70);
		p1.setPeso(74.6);
		DNI d= new DNI(50157511, 'A');
		Person p2= new Person("Elvira", 50, Sexo.MUJER, 78.3, 2, d);
		Person p3= new Person();
		p3.setNombre("Belén");
		p3.setEdad(60);
		p3.setSexo(Sexo.MUJER);
		p3.setPeso(95.0);
		p3.setAltura(1.75);
		String si=Peso.SOBREPESO.toString();
		System.out.println("¿Está " + p3.getNombre() + " en su peso ideal? " 
				+ p3.evaluateweight());
		System.out.println("¿Cuáles de ellas son mayores de edad? ");
			if(p1.isAdult()) {
				System.out.println(p1.getNombre());
			} if(p2.isAdult()) {
				System.out.println(p2.getNombre());
			} if(p3.isAdult()) {
				System.out.println(p3.getNombre());
			}
		System.out.println("El segundo paciente es: " + p2.toString());
	}
	
	
	
	
}
