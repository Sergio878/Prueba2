package es.upm.prueba;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Archivos {
	public void leerArchivo(File fileName) {
		Scanner sc;
		try {
			sc = new Scanner(fileName);
			while(sc.hasNext()) {
				System.out.println(sc.nextLine());
				
			}
			sc.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
