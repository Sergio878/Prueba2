package es.upm.aled.person;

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
	
	
	
	
	
	
}
