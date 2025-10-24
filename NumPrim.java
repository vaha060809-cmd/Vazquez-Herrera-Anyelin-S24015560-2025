import java.util.Scanner;
public class NumPrim{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.println( "Ingresa el numero: " );
	int numero, i, contador = 0;
	numero= sc.nextInt( );

		if (numero <= 1){
			System.out.println( "El numero ingresado: " + numero + " No es primo. " );	
		} else {
			for ( i = 1; i <=numero; i++){
				if (numero % i ==0)
			  	 contador++;
			}
			if (contador == 2)
			System.out.println( "El numero ingresado: " + numero + " Es primo. " );
			else
			System.out.println( "El numero ingresado: " + numero + " No es primo. " );
		}
	}
}