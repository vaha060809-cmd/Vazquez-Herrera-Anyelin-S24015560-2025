import java.util.Scanner;
class Edad{
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
	int ac, an, edad;
	System.out.println( "Ingresa tu anio de nacimiento:  " );
	an=sc.nextInt( );
	System.out.println( " Ingresa anio actual " );
	ac=sc.nextInt( );
	edad=ac-an;
	System.out.println( " Tu edad es: " + edad );
	}
}