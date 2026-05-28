package ejemplo;

public class EjemploDepuracion {


	    public static void main(String[] args) {
	        int[] numeros = {10, 20, 30, 40, 50};
	        
	        double resultado = calcularPromedio(numeros);
	        
	        System.out.println("El promedio es: " + resultado);
	    }

	    public static double calcularPromedio(int[] lista) {
	        int suma = 0;
	        
	        // Aquí hay un error: el bucle cuenta un elemento de más (<= en vez de <)
	        for (int i = 0; i <= lista.length; i++) {

	        	
	        	
	        	
	        	
	        	
	        	
	        	suma += lista[i]; 
	        }
	        
	        double promedio = suma / lista.length;
	        return promedio;
	    }
	}

