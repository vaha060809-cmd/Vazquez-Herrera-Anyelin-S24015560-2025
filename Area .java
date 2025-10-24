import java.util.Scanner;
class Area{
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
	double radio, longitud, area, pi=3.1416;
	System.out.println("Coloca el radio");
	radio=sc.nextDouble( );
	longitud = (2* pi) * radio;
	area = (pi * radio )* radio;
	System.out.println( "Tu longitud es: " + longitud );
	System.out.println( "Tu area es: " + area );
	}
}