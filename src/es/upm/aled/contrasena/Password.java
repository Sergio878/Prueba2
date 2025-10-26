package es.upm.aled.contrasena;

public class Password {
	private int longitud;
	private String password;
	
	public Password(){
		if(this.longitud==0) {
			this.longitud=8;
			this.password=generatePassword();
		} 
	}
	public Password(int longitud) {
		this.longitud=longitud;
		this.password= generatePassword();
		
		//Convierto mi string de contraseñas en un array de caracteres 
		char[] caracteres = password.toCharArray();
		
		for(int i=0; i<caracteres.length; i++) {
			caracteres[i]=(char) Math.random();
		}
	}
	
	public int getLognitud() {
		return longitud;
	}
	public void setLongitud(int longitud) {
		this.longitud=longitud;
	}
	
	public String getPassword() {
		return password;
	}
	public String toString() {
		return "[Password: " + password + "]";
	}
	
	public boolean isStrong() {
		
		//Convierto mi string de contraseña en un array de caracteres 
		char[] caracteres = password.toCharArray();
		
		int numMayusculas=0;
		int numMinusculas=0;
		int totalNumeros=0;
		
		//Recorro  el array de caracteres para evaluar si la contraseña es fuerte
		for(int i=0; i<caracteres.length; i++) {
			if(Character.isUpperCase(caracteres[i])) {
				numMayusculas++;
			} 
			if(Character.isLowerCase(caracteres[i])) {
				numMinusculas++;
			} 
			if(Character.isDigit(caracteres[i])) {
				totalNumeros++;
			}
		}
		
		return (numMayusculas>=2 && numMinusculas>=1 && totalNumeros>=5);
	}
	
	public String generatePassword() {
		 String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	        StringBuilder sb = new StringBuilder();
	        for (int i = 0; i < longitud; i++) {
	            int index = (int)(Math.random() * chars.length());
	            sb.append(chars.charAt(index));
	        }
	        return sb.toString();
	}
	
	
	
	
 }
