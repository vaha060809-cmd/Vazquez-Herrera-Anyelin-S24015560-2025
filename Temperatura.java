import java.util.Scanner;
class Temperatura{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in );
	double fahrenheit, centigrados,temabsoluta;
	System.out.println( "Ingresa tu temperatura " );
	centigrados= sc.nextDouble( );
	fahrenheit=(centigrados *9) / 5 + 32;
	temabsoluta=(centigrados+27315);
	System.out.println( "=================Cambios de grados centigrados.=================" );
	System.out.println( "Tu conversion a fahrenhei es:" + fahrenheit );
	System.out.println( "Tu conversion a temperatura absoluta es:" + temabsoluta );
	}
}